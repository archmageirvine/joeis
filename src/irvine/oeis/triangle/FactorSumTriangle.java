package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Unordered factorizations by product and sum of the factors.
 * @author Gregory Morse
 */
public class FactorSumTriangle extends LambdaTable {

  /**
   * Count factorizations.
   * @param product prescribed product
   * @param sum prescribed sum
   * @param ones whether to allow padding with ones
   * @param distinct whether the factors must be distinct
   */
  public static Z count(final int product, final int sum, final boolean ones, final boolean distinct) {
    return count(product, sum, 2, ones, distinct);
  }

  private static Z count(final int product, final int sum, final int min, final boolean ones, final boolean distinct) {
    if (product == 1) {
      return sum == 0 || (ones && (!distinct || sum == 1)) ? Z.ONE : Z.ZERO;
    }
    Z total = Z.ZERO;
    if (product >= min && product <= sum) {
      total = count(1, sum - product, min, ones, distinct);
    }
    for (int d = min; d <= product / d && d <= sum / 2; ++d) {
      if (product % d == 0) {
        total = total.add(count(product / d, sum - d, distinct ? d + 1 : d, ones, distinct));
      }
    }
    return total;
  }

  /**
   * Construct the triangle.
   * @param ones whether to allow padding with ones
   * @param distinct whether the factors must be distinct
   */
  protected FactorSumTriangle(final boolean ones, final boolean distinct) {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> count(n, k, ones, distinct));
  }
}
