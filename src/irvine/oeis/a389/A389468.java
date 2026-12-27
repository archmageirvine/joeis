package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a003.A003961;

/**
 * A389468 Irregular triangle T(n, k) read by rows, giving on row n all A389467(n) natural numbers in range [n, A003961(n)-1] that are coprime to n.
 * @author Gregory Morse
 */
public class A389468 extends AbstractSequence {

  private final A003961 mShift = new A003961();
  private Z mN = Z.ZERO;
  private Z mK = Z.ZERO;
  private Z mEnd = Z.ZERO;

  /** Construct the sequence. */
  public A389468() {
    super(3);
  }

  @Override
  public Z next() {
    do {
      while (mK.compareTo(mEnd) >= 0) {
        mN = mN.add(1);
        mEnd = mShift.next();
        mK = mN;
      }
      mK = mK.add(1);
    } while (!mK.subtract(1).gcd(mN).isOne());
    return mK.subtract(1);
  }
}
