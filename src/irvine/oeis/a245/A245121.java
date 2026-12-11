package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A245121 Number of n-node rooted identity trees with thinning limbs and root outdegree (branching factor) 2.
 * @author Gregory Morse
 */
public class A245121 extends LambdaSequence {

  /** Construct the sequence. */
  public A245121() {
    super(4, new MonotoneLimbTrees(false, true, 2).column(2));
  }
}
