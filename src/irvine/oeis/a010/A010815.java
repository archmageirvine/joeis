package irvine.oeis.a010;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001318;

/**
 * A010815 From Euler's Pentagonal Theorem: coefficient of q^n in Product_{m&gt;=1} (1 - q^m).
 * @author Sean A. Irvine
 */
public class A010815 extends Sequence0 {

  private final A001318 mPentagonal = new A001318();
  private Z mNext = mPentagonal.next();
  private Z mN = Z.NEG_ONE;
  private int mIndex = 0;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (!mN.equals(mNext)) {
      return Z.ZERO;
    }
    mNext = mPentagonal.next();
    return (++mIndex & 2) == 0 ? Z.ONE : Z.NEG_ONE;
  }
}
