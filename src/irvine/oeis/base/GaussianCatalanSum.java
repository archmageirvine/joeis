package irvine.oeis.base;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Real or imaginary part of the Catalan sum with powers of i.
 * @author Gregory Morse
 */
public class GaussianCatalanSum extends LambdaSequence {

  /**
   * Choose the real or imaginary part.
   * @param imaginary true for the imaginary part
   */
  protected GaussianCatalanSum(final boolean imaginary) {
    super(0, n -> {
      Z sum = Z.ZERO;
      for (long k = imaginary ? 1 : 0; k <= n; k += 2) {
        final Z term = Binomial.binomial((n + k) / 2, k).multiply(Functions.CATALAN.z(k));
        sum = (k & 2) == 0 ? sum.add(term) : sum.subtract(term);
      }
      return sum;
    });
  }
}
