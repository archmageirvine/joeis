package irvine.math.polynomial;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Integral evaluation of a Touchard polynomial at a rational point.
 * @author Gregory Morse
 */
public final class ScaledTouchard {
  private ScaledTouchard() { }

  /**
   * Compute the degree-n Touchard polynomial at p/q, multiplied by q^n.
   * @param n degree
   * @param p numerator
   * @param q nonzero denominator
   * @return the scaled value
   */
  public static Z value(final int n, final long p, final long q) {
    Z result = Z.ONE;
    Z power = Z.ONE;
    for (int j = n - 1; j >= 0; --j) {
      power = power.multiply(q);
      result = result.multiply(p).add(Functions.STIRLING2.z(n, j).multiply(power));
    }
    return result;
  }
}
