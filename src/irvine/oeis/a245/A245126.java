package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A245126 Number of n-node rooted identity trees with thinning limbs and root outdegree (branching factor) 7.
 * @author Gregory Morse
 */
public class A245126 extends LambdaSequence {

  /** Construct the sequence. */
  public A245126() {
    super(25, new MonotoneLimbTrees(false, true, 7).column(7));
  }
}
