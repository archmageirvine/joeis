package irvine.oeis.a205;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a050.A050446;
import irvine.oeis.triangle.DirectArray;

/**
 * A205497 Triangle read by rows: Zig-zag Eulerian number triangle T(n, k).
 * @author Gregory Morse
 */
public class A205497 extends Sequence0 implements DirectArray {

  private final A050446 mOrder = new A050446();
  private int mN = -1;
  private int mK;
  private Polynomial<Z> mRow = Polynomial.create(Z.ONE);

  @Override
  public Z a(final long n, final long k) {
    if (k < 0 || k > Math.max(0, n - 2)) {
      return Z.ZERO;
    }
    // A050446(n,m-1) counts weak alternating words on [m]. Split
    // at the first maximum to obtain its existing recurrence.
    // Multiply the order-polynomial series by (1-x)^(n+1), removing
    // its initial x, to count extensions by their number of descents.
    Z result = Z.ZERO;
    for (long j = 0; j <= k; ++j) {
      final Z term = Binomial.binomial(n + 1, j).multiply(mOrder.get(n, k - j));
      result = (j & 1) == 0 ? result.add(term) : result.subtract(term);
    }
    return result;
  }

  /**
   * Return the zig-zag Eulerian polynomial with constant coefficient one.
   * @param n number of poset elements
   * @return the polynomial by number of descents
   */
  public Polynomial<Z> polynomial(final int n) {
    final Z[] row = new Z[Math.max(1, n - 1)];
    for (int k = 0; k < row.length; ++k) {
      row[k] = a(n, k);
    }
    return Polynomial.create(row);
  }

  /**
   * Count extensions whose number of descents has a specified parity.
   * @param n number of poset elements
   * @param parity zero for even, one for odd
   * @return the parity sum
   */
  public Z paritySum(final int n, final int parity) {
    final Polynomial<Z> row = polynomial(n);
    Z sum = Z.ZERO;
    for (int k = parity; k <= row.degree(); k += 2) {
      sum = sum.add(row.coeff(k));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (mK > mRow.degree() || mN < 0) {
      mRow = polynomial(++mN);
      mK = 0;
    }
    return mRow.coeff(mK++);
  }
}
