package irvine.oeis.a244;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A244708 Number of n-node unlabeled rooted trees with thinning limbs and root outdegree (branching factor) 7.
 * @author Gregory Morse
 */
public class A244708 extends LambdaSequence {

  /** Construct the sequence. */
  public A244708() {
    super(8, new MonotoneLimbTrees(false, false, 7).column(7));
  }
}
