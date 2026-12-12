package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a102.A102476;

/**
 * A272590 a(n) is the smallest number m such that the multiplicative group modulo m is the direct product of n cyclic groups.
 * @author Gregory Morse
 */
public class A272590 extends Sequence1 {

  private final Sequence mLeast = new A102476().skip(2);
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.TWO;
    }
    return mLeast.next();
  }
}
