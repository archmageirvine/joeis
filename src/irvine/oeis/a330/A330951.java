package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.EulerTransform;

/**
 * A330951 Number of singleton-reduced unlabeled rooted trees with n nodes.
 * @author Gregory Morse
 */
public class A330951 extends Sequence1 {
  private Z mTrees = Z.ONE;
  private Z mSingleChild = Z.ZERO;
  private final EulerTransform mAll = new EulerTransform() {
    @Override
    protected Z advance() {
      return mTrees;
    }
  };
  private final EulerTransform mDisallowed = new EulerTransform() {
    @Override
    protected Z advance() {
      return mSingleChild;
    }
  };

  @Override
  public Z next() {
    final Z count = mTrees;
    mTrees = mAll.next().subtract(mDisallowed.next());
    mSingleChild = count.subtract(mSingleChild);
    return count;
  }
}
