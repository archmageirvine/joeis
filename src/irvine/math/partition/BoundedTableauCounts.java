package irvine.math.partition;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Semistandard tableaux with a bounded alphabet.
 * @author Gregory Morse
 */
public final class BoundedTableauCounts extends MemoryFunctionInt2<Z> {

  @Override
  protected Z compute(final int n, final int k) {
    if (n <= 1) {
      return n == 0 ? Z.ONE : Z.valueOf(k);
    }
    // The column generating function is (1-x)^(-k)(1-x^2)^(-binomial(k,2)).
    // Its logarithmic derivative is (k + k^2*x)/(1-x^2).
    return get(n - 1, k).multiply(k).add(get(n - 2, k).multiply((long) k * k + n - 2)).divide(n);
  }

  /**
   * Count tableaux in which every letter of the alphabet occurs.
   * @param n number of cells
   * @param k alphabet size
   * @return count including the empty tableau on the empty alphabet
   */
  public Z surjective(final int n, final int k) {
    Z result = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Z term = Binomial.binomial(k, j).multiply(get(n, j));
      result = result.signedAdd(((k - j) & 1) == 0, term);
    }
    return result;
  }
}
