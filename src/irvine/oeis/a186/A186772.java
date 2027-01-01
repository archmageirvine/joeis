package irvine.oeis.a186;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A186772 Largest coefficient of (1)(1+1x)(1+1x+2x^2)*...*(1+1x+2x^2+...+n*x^n).
 * @author Gregory Morse
 */
public class A186772 extends Sequence1 {

  private final int mShift;
  private Polynomial<Z> mP = Polynomial.create(1);
  private int mN = -1;

  protected A186772(final int shift) {
    mShift = shift;
  }

  /** Construct the sequence. */
  public A186772() {
    this(0);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Multiplying the new factor by (1-x)^2 leaves only its boundary terms.
    final Polynomial<Z> q = Polynomial.create(new Z[0]);
    Z first = Z.ZERO;
    Z sum = Z.ZERO;
    Z max = Z.ZERO;
    for (int k = 0; k <= mP.degree() + mN; ++k) {
      first = first.add(mP.coeff(k))
        .subtract(mP.coeff(k - mN - 1).multiply(mN + 1L + mShift))
        .add(mP.coeff(k - mN - 2).multiply(mN + mShift));
      if (mShift == 0) {
        first = first.subtract(mP.coeff(k - 1)).add(mP.coeff(k - 2));
      }
      sum = sum.add(first);
      q.add(sum);
      max = max.max(sum);
    }
    mP = q;
    return max;
  }
}
