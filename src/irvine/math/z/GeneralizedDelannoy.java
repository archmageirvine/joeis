package irvine.math.z;

/**
 * Equal-endpoint paths with unit coordinate and all-coordinate steps.
 * @author Gregory Morse
 */
public final class GeneralizedDelannoy {

  private GeneralizedDelannoy() {
  }

  /**
   * Count paths from the origin to (n,...,n).
   * @param n common endpoint coordinate
   * @param dimensions number of coordinates
   * @return the path count
   */
  public static Z count(final int n, final int dimensions) {
    if (dimensions < 2) {
      return Z.ONE;
    }
    Z sum = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      // Distribute j identical steps of each coordinate among n-j diagonal steps.
      Z term = Z.ONE;
      for (int i = 0; i < dimensions; ++i) {
        term = term.multiply(Binomial.binomial(n + (long) i * j, j));
      }
      sum = sum.add(term);
    }
    return sum;
  }
}
