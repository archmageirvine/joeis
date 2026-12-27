package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A084303 Smallest x such that sigma(x) mod 6 = n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A084303 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param modulus modulus for the divisor sum
   */
  protected A084303(final int modulus) {
    super(0, FINITE, new Z[0]);
    final int[] first = new int[modulus];
    int missing = modulus;
    for (int limit = 2; missing > 0; limit *= 2) {
      final int[] sigma = new int[limit];
      for (int d = 1; d < limit; ++d) {
        for (int k = d; k < limit; k += d) {
          sigma[k] += d;
        }
      }
      for (int k = limit / 2; k < limit; ++k) {
        final int r = sigma[k] % modulus;
        if (first[r] == 0) {
          first[r] = k;
          --missing;
        }
      }
    }
    for (final int n : first) {
      add(Z.valueOf(n));
    }
  }

  /** Construct the sequence. */
  public A084303() {
    this(6);
  }
}
