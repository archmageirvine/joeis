package irvine.oeis.a244;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A244705 Number of n-node unlabeled rooted trees with thinning limbs and root outdegree (branching factor) 4.
 * @author Gregory Morse
 */
public class A244705 extends LambdaSequence {

  /** Construct the sequence. */
  public A244705() {
    super(5, new MonotoneLimbTrees(false, false, 4).column(4));
  }
}
