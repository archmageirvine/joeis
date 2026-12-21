package irvine.oeis.a231;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A231154 Triangular array read by rows: row n shows the coefficients of the polynomial u(n) = c(0) + c(1)*x + ... + c(n)*x^n which is the numerator of the n-th convergent of the continued fraction [k, k, k, ... ], where k = (x + 1)/(x - 1).
 * @author Gregory Morse
 */
public class A231154 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Polynomial<Z> mP;
  private final Polynomial<Z> mQ2;
  private Polynomial<Z> mPrev;
  private Polynomial<Z> mRow;
  private int mK = -1;

  protected A231154(final Polynomial<Z> p, final Polynomial<Z> q, final boolean numerator) {
    mP = p;
    mQ2 = RING.multiply(q, q);
    mPrev = numerator ? RING.one() : RING.zero();
    mRow = numerator ? p : q;
  }

  /** Construct the sequence. */
  public A231154() {
    this(Polynomial.create(1, 1), Polynomial.create(-1, 1), true);
  }

  @Override
  public Z next() {
    if (++mK > mRow.degree()) {
      // Multiplying the n-th continuant by q^n clears the partial denominators.
      final Polynomial<Z> next = RING.add(RING.multiply(mP, mRow), RING.multiply(mQ2, mPrev));
      mPrev = mRow;
      mRow = next;
      mK = 0;
    }
    return mRow.coeff(mK);
  }
}
