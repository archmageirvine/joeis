package irvine.oeis.gf;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * Coefficients of F = B + xy F^p by Lagrange inversion.
 * @author Gregory Morse
 */
public abstract class FussCatalanTable extends Sequence0 implements DirectSequence {

  /** How to read the coefficients of F. */
  protected enum Order { ROWS, ANTIDIAGONALS, DIAGONAL }

  private final int mPower;
  private final Order mOrder;
  private long mN = -1;

  /**
   * Construct a table.
   * @param power exponent of F
   * @param order reading order (rows for univariate B only)
   */
  protected FussCatalanTable(final int power, final Order order) {
    mPower = power;
    mOrder = order;
  }

  /**
   * Compute the coefficient of x^n y^k in B^r.
   * @param n exponent of x
   * @param k exponent of y
   * @param r power of B
   * @return the coefficient
   */
  protected abstract Z basePower(final long n, final long k, final long r);

  private Z term(final long n, final long k, final long j) {
    // F = sum_j binomial(pj,j) (xy)^j B^r / r, r = 1 + (p-1)j.
    final long r = 1 + (mPower - 1) * j;
    return Binomial.binomial(mPower * j, j).divide(r).multiply(basePower(n - j, k - j, r));
  }

  @Override
  public Z a(final long index) {
    final long row = mOrder == Order.DIAGONAL ? index : Functions.TRINV.l(index);
    final long k = mOrder == Order.DIAGONAL ? index : index - Functions.TRIANGULAR.l(row);
    if (mOrder == Order.ROWS) {
      return term(row, k, k);
    }
    final long n = mOrder == Order.DIAGONAL ? index : row - k;
    Z sum = Z.ZERO;
    for (long j = 0; j <= Math.min(n, k); ++j) {
      sum = sum.add(term(n, k, j));
    }
    return sum;
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
