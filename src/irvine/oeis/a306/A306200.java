package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransform;
import java.util.ArrayList;
import java.util.List;

/**
 * A306200 Number of unlabeled rooted semi-identity trees with n nodes.
 * @author Gregory Morse
 */
public class A306200 extends Sequence0 {
  private final List<Z> mTrees = new ArrayList<>(List.of(Z.ZERO));
  private final EulerTransform mForest = new EulerTransform() {
    @Override
    protected Z advance() {
      // Leaves may repeat, while trees of size at least two occur at most once.
      // The factor (1+x^d) can be written (1-x^(2d))/(1-x^d).
      final Z count = mTrees.get(mN);
      return (mN & 1) == 0 && mN >= 4 ? count.subtract(mTrees.get(mN / 2)) : count;
    }
  };
  private int mN = -1;
  private Z mNext = Z.ONE;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    final Z count = mNext;
    mTrees.add(count);
    mNext = mForest.next();
    return count;
  }
}
