package irvine.oeis.a230;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A230000 Triangular array read by rows: row n shows the coefficients of the polynomial u(n) = c(0) + c(1)*x + ... + c(k)*x^k which is the numerator of the n-th convergent of the continued fraction [1, 1/x, 1/x^2, ... ,1/x^n].
 * @author Gregory Morse
 */
public class A230000 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mPrev;
  private Polynomial<Z> mRow = RING.one();
  private int mN = 0;
  private int mK = -1;

  protected A230000(final boolean numerator) {
    mPrev = numerator ? RING.one() : RING.zero();
  }

  /** Construct the sequence. */
  public A230000() {
    this(true);
  }

  @Override
  public Z next() {
    if (++mK > mRow.degree()) {
      // Clear x^(-n*(n+1)/2) in the continuant recurrence.
      final Polynomial<Z> next = RING.add(mRow, mPrev.shift(2 * ++mN - 1));
      mPrev = mRow;
      mRow = next;
      mK = 0;
    }
    return mRow.coeff(mK);
  }
}
