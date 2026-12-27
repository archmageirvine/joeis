package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A345415 Table read by upward antidiagonals: Given m, n &gt;= 1, write gcd(m,n) as d = u*m+v*n where u, v are minimal; T(m,n) = u.
 * @author Gregory Morse
 */
public class A345415 extends UpperLeftTriangle {

  private final boolean mPrime;
  private final int mCoefficient;

  protected A345415(final boolean prime, final int coefficient) {
    super(1, 1, 1, 1);
    mPrime = prime;
    mCoefficient = coefficient;
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    final Z a = mPrime ? Functions.PRIME.z(i) : Z.valueOf(i);
    final Z b = mPrime ? Functions.PRIME.z(j) : Z.valueOf(j);
    return coefficient(a, b, mCoefficient);
  }

  static Z coefficient(final Z a, final Z b, final int coefficient) {
    final Z g = a.gcd(b);
    final Z x = a.divide(g);
    final Z y = b.divide(g);
    if (y.equals(Z.ONE)) {
      return coefficient == 1 ? Z.ZERO : Z.ONE;
    }
    // Choose the centered inverse, as in BezoutCoefficientSum.
    final Z r = x.modInverse(y);
    final Z u = r.multiply2().compareTo(y) > 0 ? r.subtract(y) : r;
    return coefficient == 1 ? u : Z.ONE.subtract(x.multiply(u)).divide(y);
  }

  /** Construct the sequence. */
  public A345415() {
    this(false, 1);
  }
}
