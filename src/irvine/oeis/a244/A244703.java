package irvine.oeis.a244;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A244703 Number of n-node unlabeled rooted trees with thinning limbs and root outdegree (branching factor) 2.
 * @author Gregory Morse
 */
public class A244703 extends LambdaSequence {

  /** Construct the sequence. */
  public A244703() {
    super(3, new MonotoneLimbTrees(false, false, 2).column(2));
  }
}
