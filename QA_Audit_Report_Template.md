# Cynbit Website Quality Audit Report

## 1. Objective
Evaluate the public Cynbit website for functional issues, navigation problems, usability, responsiveness, accessibility, performance observations, and basic security hygiene.

## 2. Scope
Pages included in the initial Selenium pass:
- Homepage
- Story
- Team
- Services
- Products
- Case Studies
- Careers
- Contact
- Blog
- Diaries
- Internship

The exact availability of every route must be confirmed during execution. A guessed or outdated URL is not evidence of a website defect.

## 3. Test environment
| Item | Value |
|---|---|
| Operating system | To be recorded |
| Browser/version | To be recorded |
| Selenium version | To be recorded |
| Java version | To be recorded |
| Screen sizes | 1366, 1024, 768, 390, 360 px widths |
| Test date | To be recorded |

## 4. Methodology
- Automated smoke checks using Java Selenium.
- Manual functional testing of important user journeys.
- Manual visual checks at desktop, tablet, and mobile sizes.
- Accessibility checks using keyboard navigation and browser zoom.
- Basic, non-invasive security observations only.

## 5. Execution summary
| Metric | Result |
|---|---|
| Pages tested | To be filled after execution |
| Test cases executed | To be filled |
| Passed | To be filled |
| Failed | To be filled |
| Blocked | To be filled |
| Confirmed defects | To be filled |

## 6. Findings
Insert only reproducible findings from the Bug Report. Include evidence and environment details.

## 7. Recommendations
Prioritize recommendations based on confirmed findings. Separate confirmed defects from improvement suggestions.

## 8. Limitations
- Selenium smoke checks do not prove that every control behaves correctly.
- The script does not submit live application/contact/demo forms.
- Responsive body visibility does not prove that the layout has no overflow or visual defects.
- Navigation timing measured with System.currentTimeMillis is a rough observation, not a Core Web Vitals measurement.
- Security checks are basic observations, not a penetration test.

## 9. Conclusion
Complete after executing the test suite and manual checklist. Do not claim full coverage or a defect-free site without supporting evidence.
