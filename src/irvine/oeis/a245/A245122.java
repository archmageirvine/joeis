package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A245122 Number of n-node rooted identity trees with thinning limbs and root outdegree (branching factor) 3.
 * @author Gregory Morse
 */
public class A245122 extends LambdaSequence {

  /** Construct the sequence. */
  public A245122() {
    super(7, new MonotoneLimbTrees(false, true, 3).column(3));
  }
}
