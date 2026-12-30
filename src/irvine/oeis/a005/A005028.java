package irvine.oeis.a005;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a002.A002712;
import irvine.oeis.a146.A146305;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A005028 Number of symmetric trivalent maps with n nodes.
 * @author Gregory Morse
 */
public class A005028 extends AbstractSequence {

  private final Sequence mTriangle = new A002712();
  private final Sequence mRooted = new RowSumSequence(new A146305());
  private final Polynomial<Z> mJ = Polynomial.create(Z.ONE);
  private int mN = -1;

  /** Construct the sequence. */
  public A005028() {
    super(3);
    mTriangle.next();
  }

  @Override
  public Z next() {
    // Brown, Section III, as arranged by Andrew Howroyd (A169808).
    // Setting x=y gives (J-1)/x + (J^2-1-x^2*D(x^2,x^2))/2.
    ++mN;
    final Z next = mTriangle.next();
    mJ.add(next);
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      sum = sum.add(mJ.coeff(k).multiply(mJ.coeff(mN - k)));
    }
    if ((mN & 1) == 0) {
      sum = sum.subtract(mN == 0 ? Z.ONE : mRooted.next());
    }
    return next.add(sum.divide2());
  }
}
