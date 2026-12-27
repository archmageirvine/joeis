package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A360860 Accumulation triangle of A360603 read by rows.
 * @author Gregory Morse
 */
public class A360860 extends Sequence0 {

  private final A360603 mTriangle = new A360603();
  private Z mSum = Z.ZERO;
  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
      mSum = Z.ZERO;
    }
    mSum = mSum.add(mTriangle.next());
    return mSum;
  }
}
