package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A245128 Number of n-node rooted identity trees with thinning limbs and root outdegree (branching factor) 9.
 * @author Gregory Morse
 */
public class A245128 extends LambdaSequence {

  /** Construct the sequence. */
  public A245128() {
    super(37, new MonotoneLimbTrees(false, true, 9).column(9));
  }
}
