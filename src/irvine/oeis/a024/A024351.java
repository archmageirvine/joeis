package irvine.oeis.a024;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a033.A033812;

/**
 * A024351 Primes forming a 3 X 3 magic square with prime entries and minimal constant 177 = A164843(3).
 * @author Georg Fischer, Gregory Morse
 */
public class A024351 extends A033812 {

  private static boolean admissible(final long n, final boolean includeOne) {
    return (includeOne && n == 1) || Z.valueOf(n).isProbablePrime();
  }

  // By symmetry take the top corners below the center, with distinct
  // distances u < v. The other distances are v - u and u + v.
  private static long[] first(final boolean includeOne, final boolean sorted) {
    for (long c = 1; ; ++c) {
      if (admissible(c, includeOne)) {
        for (long u = 1; 2 * u < c; ++u) {
          for (long v = u + 1; u + v < c; ++v) {
            if (v != 2 * u) {
              final long[] terms = square(c, -u, -v);
              if (Arrays.stream(terms).allMatch(t -> admissible(t, includeOne))) {
                if (sorted) {
                  Arrays.sort(terms);
                }
                return terms;
              }
            }
          }
        }
      }
    }
  }

  protected A024351(final boolean includeOne, final boolean sorted) {
    super(first(includeOne, sorted));
  }

  /** Construct the sequence. */
  public A024351() {
    this(false, true);
  }
}
