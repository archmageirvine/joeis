package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A245124 Number of n-node rooted identity trees with thinning limbs and root outdegree (branching factor) 5.
 * @author Gregory Morse
 */
public class A245124 extends LambdaSequence {

  /** Construct the sequence. */
  public A245124() {
    super(15, new MonotoneLimbTrees(false, true, 5).column(5));
  }
}
