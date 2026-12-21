package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.tree.BalancedReducedTrees;

/**
 * A320179 Regular triangle where T(n,k) is the number of unlabeled series-reduced rooted trees with n leaves in which every leaf is at height k.
 * @author Gregory Morse
 */
public class A320179 extends BalancedReducedTrees {

  private Z[] mRow;
  private int mN = 0;
  private int mK = 0;

  /** Construct the sequence. */
  public A320179() {
    super(new LambdaSequence(1, k -> k == 1 ? Z.ONE : Z.ZERO));
  }

  @Override
  public Z next() {
    if (mK == mN) {
      mRow = nextRow();
      ++mN;
      mK = 0;
    }
    final int k = mK++;
    return k < mRow.length ? mRow[k] : Z.ZERO;
  }
}
