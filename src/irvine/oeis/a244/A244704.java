package irvine.oeis.a244;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A244704 Number of n-node unlabeled rooted trees with thinning limbs and root outdegree (branching factor) 3.
 * @author Gregory Morse
 */
public class A244704 extends LambdaSequence {

  /** Construct the sequence. */
  public A244704() {
    super(4, new MonotoneLimbTrees(false, false, 3).column(3));
  }
}
