package irvine.oeis.a244;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A244707 Number of n-node unlabeled rooted trees with thinning limbs and root outdegree (branching factor) 6.
 * @author Gregory Morse
 */
public class A244707 extends LambdaSequence {

  /** Construct the sequence. */
  public A244707() {
    super(7, new MonotoneLimbTrees(false, false, 6).column(6));
  }
}
