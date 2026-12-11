package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A245127 Number of n-node rooted identity trees with thinning limbs and root outdegree (branching factor) 8.
 * @author Gregory Morse
 */
public class A245127 extends LambdaSequence {

  /** Construct the sequence. */
  public A245127() {
    super(31, new MonotoneLimbTrees(false, true, 8).column(8));
  }
}
