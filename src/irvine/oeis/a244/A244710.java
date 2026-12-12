package irvine.oeis.a244;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A244710 Number of n-node unlabeled rooted trees with thinning limbs and root outdegree (branching factor) 9.
 * @author Gregory Morse
 */
public class A244710 extends LambdaSequence {

  /** Construct the sequence. */
  public A244710() {
    super(10, new MonotoneLimbTrees(false, false, 9).column(9));
  }
}
