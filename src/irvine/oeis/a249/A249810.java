package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003961;

/**
 * A249810 a(1) = 0, a(n) = A078898(A003961(n)).
 * @author Gregory Morse
 */
public class A249810 extends Sequence1 {

  private final A003961 mShift = new A003961();
  private final EratosthenesFactorization mModel = new EratosthenesFactorization();
  private final boolean mDifference;
  private Z mN = Z.ZERO;

  protected A249810(final boolean difference) {
    mDifference = difference;
  }

  /** Construct the sequence. */
  public A249810() {
    this(false);
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z shifted = mShift.next();
    if (mN.isOne()) {
      return Z.ZERO;
    }
    final Z column = mModel.column(shifted, false);
    return mDifference ? column.subtract(mModel.column(mN, false)) : column;
  }
}
