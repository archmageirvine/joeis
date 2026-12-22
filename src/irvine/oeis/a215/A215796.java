package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.ExponentiationTrees;

/**
 * A215796 Number of distinct values taken by 7th derivative of x^x^...^x (with n x's and parentheses inserted in all possible ways) at x=1.
 * @author Gregory Morse
 */
public class A215796 extends Sequence1 {

  private final ExponentiationTrees mTrees = new ExponentiationTrees();
  private int mN = 0;

  @Override
  public Z next() {
    return mTrees.distinct(7, ++mN);
  }

  /** Construct the sequence. */
  public A215796() {
    super();
  }
}
