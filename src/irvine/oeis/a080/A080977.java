package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A080977 a(n) = A080272(2*n)/A080292(n).
 * @author Gregory Morse
 */
public class A080977 extends Sequence0 {

  private final Sequence mTrees = new A080272();
  private final Sequence mReduced = new A080292();
  private boolean mSkip = false;

  @Override
  public Z next() {
    if (mSkip) {
      mTrees.next();
    }
    mSkip = true;
    return mTrees.next().divide(mReduced.next());
  }
}
