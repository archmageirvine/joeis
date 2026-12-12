package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ThickeningLimbTrees;

/**
 * A245150 Number of n-node unlabeled rooted trees with thickening limbs and root outdegree (branching factor) 10.
 * @author Gregory Morse
 */
public class A245150 extends LambdaSequence {

  /** Construct the sequence. */
  public A245150() {
    super(11, new ThickeningLimbTrees().column(10));
  }
}
