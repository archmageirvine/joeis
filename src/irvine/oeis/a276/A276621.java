package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a261.A261233;

/**
 * A276621 After a(0)=0, each n occurs A261234(n-1) times.
 * @author Gregory Morse
 */
public class A276621 extends Sequence0 {

  private final A261233 mEnds = new A261233();
  private Z mEnd = Z.NEG_ONE;
  private Z mN = Z.NEG_ONE;
  private Z mBlock = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.compareTo(mEnd) > 0) {
      mEnd = mEnds.next();
      mBlock = mBlock.add(1);
    }
    return mBlock;
  }
}
