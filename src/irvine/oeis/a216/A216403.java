package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.ExponentiationTrees;

/**
 * A216403 Number of distinct values taken by 10th derivative of x^x^...^x (with n x's and parentheses inserted in all possible ways) at x=1.
 * @author Gregory Morse
 */
public class A216403 extends Sequence1 {

  private final ExponentiationTrees mTrees = new ExponentiationTrees();
  private int mN = 0;

  @Override
  public Z next() {
    return mTrees.distinct(10, ++mN);
  }

  /** Construct the sequence. */
  public A216403() {
    super();
  }
}
