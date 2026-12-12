package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotoneLimbTrees;

/**
 * A245123 Number of n-node rooted identity trees with thinning limbs and root outdegree (branching factor) 4.
 * @author Gregory Morse
 */
public class A245123 extends LambdaSequence {

  /** Construct the sequence. */
  public A245123() {
    super(11, new MonotoneLimbTrees(false, true, 4).column(4));
  }
}
