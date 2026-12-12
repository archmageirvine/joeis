package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A245125 Number of n-node rooted identity trees with thinning limbs and root outdegree (branching factor) 6.
 * @author Gregory Morse
 */
public class A245125 extends LambdaSequence {

  /** Construct the sequence. */
  public A245125() {
    super(20, new MonotoneLimbTrees(false, true, 6).column(6));
  }
}
