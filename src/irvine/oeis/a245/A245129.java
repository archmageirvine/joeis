package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A245129 Number of n-node rooted identity trees with thinning limbs and root outdegree (branching factor) 10.
 * @author Gregory Morse
 */
public class A245129 extends LambdaSequence {

  /** Construct the sequence. */
  public A245129() {
    super(43, new MonotoneLimbTrees(false, true, 10).column(10));
  }
}
