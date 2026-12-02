# Cynbit Website QA – Manual Checklist

**Website:** https://www.cynbit.in/  
**Tester:** ____________________  
**Date/time:** ____________________  
**Browser/version:** ____________________  
**Operating system:** ____________________  

Mark each item Pass, Fail, Blocked, or Not Applicable. Record evidence for every failure.

## 1. Navigation and content
- [ ] Header logo returns to homepage.
- [ ] Every main navigation item opens the correct page.
- [ ] Footer links open the correct destinations.
- [ ] Browser Back and Forward work as expected.
- [ ] No menu item overlaps or becomes inaccessible on smaller screens.
- [ ] Page titles and main headings match the page content.
- [ ] No visibly truncated, duplicated, or overlapping text.

## 2. Careers and QA Testing Intern journey
- [ ] Careers page loads and displays internship openings.
- [ ] QA Testing Intern role is visible.
- [ ] View Details opens the correct role details page.
- [ ] Apply action opens the expected application workflow.
- [ ] Required fields are clearly marked.
- [ ] Invalid and missing values show understandable validation messages.
- [ ] No application is submitted using real personal data during testing.

## 3. Products demo-request form
- [ ] Products page and Schedule a Demo section load.
- [ ] Product selection can be changed.
- [ ] Full Name field accepts normal text.
- [ ] Work Email rejects malformed email addresses.
- [ ] Company Name accepts normal text.
- [ ] Message field accepts text.
- [ ] Required fields show validation when left empty.
- [ ] Submit action shows a clear success or error result (only submit with permission and approved test data).
- [ ] Repeated clicks do not create duplicate requests (only test with authorization).

## 4. Contact page and contact methods
- [ ] Contact page loads.
- [ ] Email links open a mail application or valid mailto destination.
- [ ] Telephone links use valid tel destinations.
- [ ] Contact details are readable on mobile.
- [ ] Any contact form validates empty and malformed values.

## 5. Links, buttons, images
- [ ] Important internal links open the expected destination.
- [ ] External links open the intended site.
- [ ] No links lead to browser error pages or unexpected 404 pages.
- [ ] Buttons have clear labels and perform the advertised action.
- [ ] Images load without broken-image icons.
- [ ] Informative images have meaningful alternative text.
- [ ] Decorative images do not create confusing screen-reader announcements.

## 6. Responsive layout
Test at 1366x900, 1024x900, 768x900, 390x844, and 360x800 where available.
- [ ] No horizontal scrolling on the page unless intentionally required.
- [ ] Header and mobile menu fit the viewport.
- [ ] Text is readable without zooming.
- [ ] Buttons and form controls are not clipped or overlapping.
- [ ] Images resize without distortion.
- [ ] Footer columns stack appropriately.
- [ ] Modal/dialog content, if present, fits the viewport.

## 7. Accessibility
- [ ] All interactive controls can be reached using Tab.
- [ ] Focus indicator is visible.
- [ ] Enter/Space activates appropriate controls.
- [ ] Focus order follows a logical reading order.
- [ ] Form fields have programmatic labels.
- [ ] Heading levels are meaningful and sequential.
- [ ] Text/background contrast is readable.
- [ ] Link text makes sense out of context.
- [ ] Page remains usable at browser zoom 200%.

## 8. Performance and compatibility
- [ ] Homepage and key pages load without prolonged blank states.
- [ ] Large images do not visibly delay content unnecessarily.
- [ ] No repeated layout shifts make controls difficult to use.
- [ ] Test in current Chrome and one additional browser if available.
- [ ] Test on a real mobile device or browser device emulation.

## 9. Basic security observations (non-invasive only)
- [ ] Public pages use HTTPS.
- [ ] No mixed-content browser warnings appear.
- [ ] External links opening new tabs use safe rel attributes where appropriate.
- [ ] No secrets, tokens, or private data are visibly exposed in page content or URLs.
- [ ] Forms explain what information is required and why where appropriate.
- [ ] Do not perform penetration testing, directory scanning, injection attacks, or load testing without written authorization.

## 10. Evidence and closure
- [ ] Screenshot captured for each confirmed defect.
- [ ] Exact URL and browser/device recorded.
- [ ] Steps to reproduce are repeatable.
- [ ] Expected and actual results are written clearly.
- [ ] Severity and priority are assigned with rationale.
- [ ] Retest result recorded after any fix.
