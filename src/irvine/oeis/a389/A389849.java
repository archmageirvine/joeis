package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A389849 Smallest number of the form a^b, with 1 &lt; a and 1 &lt; b and a != b, for which the digit sets of a^b and b^a share exactly n digits.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A389849 extends FiniteSequence {

  private static int reverseMask(final int base, final long exponent, final int required) {
    // When the final 60 digits already contain all the required digits, no others can matter.
    if (exponent >= 200) {
      final String suffix = Z.valueOf(base).modPow(Z.valueOf(exponent), Z.TEN.pow(60)).toString();
      final int found = mask(suffix) | (suffix.length() < 60 ? 1 : 0);
      if ((found & required) == required) {
        return found;
      }
    }
    return mask(Z.valueOf(base).pow(exponent).toString());
  }

  private static int mask(final String s) {
    int bits = 0;
    for (int k = 0; k < s.length(); ++k) {
      bits |= 1 << (s.charAt(k) - '0');
    }
    return bits;
  }

  /** Construct the sequence. */
  public A389849() {
    super(0, FINITE, new Z[0]);
    final long[] first = new long[11];
    int missing = 11;
    int least = 0;
    for (long limit = 10; missing > 0; limit *= 10) {
      for (long a = 2; a * a < limit; ++a) {
        long value = a;
        for (int b = 2; value * a < limit; ++b) {
          value *= a;
          if (a != b && value >= limit / 10) {
            final int digits = mask(Long.toString(value));
            if (Integer.bitCount(digits) >= least) {
              final int n = Integer.bitCount(digits & reverseMask(b, a, digits));
              if (first[n] == 0) {
                first[n] = value;
                --missing;
              } else if (value < first[n]) {
                first[n] = value;
              }
            }
          }
        }
      }
      // Only after completing this decade are the minima final.
      while (least < first.length && first[least] != 0) {
        ++least;
      }
    }
    for (final long t : first) {
      add(Z.valueOf(t));
    }
  }
}
