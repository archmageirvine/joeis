package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A120903 Triangle T, read by rows, that satisfies matrix equation: T + (T-I)^2 = C, where C is Pascal's triangle.
 * @author Gregory Morse
 */
public class A120903 extends Triangle {

  private final int mSign;

  /**
   * Solve T + sign * (T - I)^2 = Pascal.
   * @param sign coefficient of the square
   */
  public A120903(final int sign) {
    mSign = sign;
    hasRAM(false);
  }

  /** Construct the sequence. */
  public A120903() {
    this(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k > 0) {
      return Functions.BINOMIAL.z(n, k).multiply(get(n - k, 0));
    }
    Z sum = Z.ZERO;
    for (int j = 1; j < n; ++j) {
      sum = sum.add(Functions.BINOMIAL.z(n, j).multiply(get(n - j, 0)).multiply(get(j, 0)));
    }
    return Z.ONE.subtract(sum.multiply(mSign));
  }
}
