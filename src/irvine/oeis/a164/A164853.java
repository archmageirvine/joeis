package irvine.oeis.a164;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001358;

/**
 * A164853 a(n) = lcm(first n semiprimes).
 * @author Gregory Morse
 */
public class A164853 extends Sequence1 {

  private final A001358 mSeq = new A001358();
  private Z mLcm = Z.ONE;

  @Override
  public Z next() {
    mLcm = mLcm.lcm(mSeq.next());
    return mLcm;
  }
}
