package irvine.oeis.a244;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A244706 Number of n-node unlabeled rooted trees with thinning limbs and root outdegree (branching factor) 5.
 * @author Gregory Morse
 */
public class A244706 extends LambdaSequence {

  /** Construct the sequence. */
  public A244706() {
    super(6, new MonotoneLimbTrees(false, false, 5).column(5));
  }
}
