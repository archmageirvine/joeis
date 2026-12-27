package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A306425 Smallest m such that A306305(m) = n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A306425 extends FiniteSequence {

  /** Construct the sequence. */
  public A306425() {
    super(0, FINITE, new int[0]);
    // Chai Wah Wu's bound from the last three digits of the successive doublings.
    final int[] first = new int[22];
    int missing = first.length;
    for (int m = 1; missing > 0; ++m) {
      int n = 0;
      for (long k = m; !hasPair(k); k *= 2) {
        ++n;
      }
      if (first[n] == 0) {
        first[n] = m;
        --missing;
      }
    }
    for (final int m : first) {
      add(Z.valueOf(m));
    }
  }

  private static boolean hasPair(long k) {
    while (k >= 10) {
      if (k % 100 % 11 == 0) {
        return true;
      }
      k /= 10;
    }
    return false;
  }
}
