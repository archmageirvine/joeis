package irvine.oeis.a244;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A244709 Number of n-node unlabeled rooted trees with thinning limbs and root outdegree (branching factor) 8.
 * @author Gregory Morse
 */
public class A244709 extends LambdaSequence {

  /** Construct the sequence. */
  public A244709() {
    super(9, new MonotoneLimbTrees(false, false, 8).column(8));
  }
}
