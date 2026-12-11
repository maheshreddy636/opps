import subprocess
import tempfile
import unittest
from pathlib import Path


def run(class_name, *arguments, stdin=""):
    return subprocess.run(["java", class_name, *arguments], input=stdin, capture_output=True,
                          text=True, check=True, timeout=5).stdout


class LabTests(unittest.TestCase):
    def test_employee_id_range_and_age_boundaries(self):
        for number, age in [(1000, 1), (9999, 50)]:
            with self.subTest(number=number, age=age):
                self.assertIn("created successfully", run("EmployeeValidation", stdin=f"{number}\nAsha\n{age}\n"))
        for number, age in [(999, 30), (10000, 30), (1001, 0), (1001, 51)]:
            with self.subTest(number=number, age=age):
                self.assertIn("Error:", run("EmployeeValidation", stdin=f"{number}\nAsha\n{age}\n"))

    def test_employee_handles_incomplete_inputs_and_requires_a_letter(self):
        for name in ["", " 123 ", "--"]:
            self.assertIn("Name must contain", run("EmployeeValidation", stdin=f"1001\n{name}\n30\n"))
        self.assertIn("incomplete", run("EmployeeValidation", stdin="1001\n"))

    def test_byte_and_character_streams_agree_on_utf8(self):
        with tempfile.TemporaryDirectory() as folder:
            path = Path(folder) / "notes with spaces.txt"
            for content, total, most in [("aA ee ऋ é", 4, "a, e"), ("rhythms", 0, "none"), ("", 0, "none")]:
                with self.subTest(content=content):
                    path.write_text(content, encoding="utf-8")
                    output = run("FileHandlingVowelCounter", str(path))
                    self.assertEqual(output.count("Total vowels: " + str(total)), 2)
                    self.assertEqual(output.count("Most frequent vowel: " + most + "\n"), 2)

    def test_original_menu_recovers_from_mistyped_choice(self):
        output = run("FileHandlingVowelCounter", stdin="wrong\n9\n")
        self.assertIn("Enter a menu number", output)
        self.assertIn("Exiting program", output)
        self.assertIn("Input ended", run("FileHandlingVowelCounter", stdin="1\n"))
