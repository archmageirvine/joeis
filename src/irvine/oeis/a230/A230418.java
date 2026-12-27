package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a219.A219666;

/**
 * A230418 a(n) = the least k such that after having climbed k steps up from the root of the infinite trunk of the factorial beanstalk we have reached integer which is at least n.
 * @author Gregory Morse
 */
public class A230418 extends Sequence0 {

  private final A219666 mTrunk = new A219666();
  private Z mNext = mTrunk.next();
  private long mN = -1;
  private long mK;

  @Override
  public Z next() {
    if (mNext.compareTo(++mN) < 0) {
      mNext = mTrunk.next();
      ++mK;
    }
    return Z.valueOf(mK);
  }
}
