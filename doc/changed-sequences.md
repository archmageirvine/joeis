# Checking changed sequences

From a clean jOEIS checkout, compile the classes and tests first. The two
revisions below are the last tested commits in **different** repositories.
Use a populated local oeisdata checkout, not a stripped.gz file.

    ant compile-src compile-test
    python3 tools/changed-sequences.py JOEIS_BASE ../oeisdata --oeis-base OEIS_BASE --list
    python3 tools/changed-sequences.py JOEIS_BASE ../oeisdata --oeis-base OEIS_BASE --timeout 30

The selector uses Git-tracked source changes in jOEIS and, with --oeis-base,
changed sequence records and standard b-file paths in oeisdata. It walks
reverse source references, including literal A-number lookups. Add new
sources to the index first. Rebuild after changing branches.

The worker compares the first offset and displayed DATA, respecting
test-terms.dat. PASS reports tested/available terms; SKIP is not a pass.
A b-file change triggers a DATA check, not a full b-file replay. A timeout
or failure restarts the worker at the next sequence and makes the command
exit unsuccessfully. The timeout includes initialization.

This is a quick check, not a replacement for ant all-tests. Text references
can overselect classes and miss computed names, resource dependencies and
shared state. Run the full suite periodically and after broad library,
resource, test infrastructure or concurrency changes.
