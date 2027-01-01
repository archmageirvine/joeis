package irvine.oeis.a359;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A359749 Numbers k such that k and k+1 do not share a common exponent in their prime factorizations.
 * @author Gregory Morse
 */
public class A359749 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A359749() {
    super(1, 1, n -> {
      final int[] a = FactorUtils.sortedPrimeSignature(Z.valueOf(n));
      final int[] b = FactorUtils.sortedPrimeSignature(Z.valueOf(n + 1));
      for (final int i : a) {
        for (final int j : b) {
          if (i == j) {
            return false;
          }
        }
      }
      return true;
    });
  }
}
