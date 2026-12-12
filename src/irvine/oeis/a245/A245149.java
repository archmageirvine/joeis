package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ThickeningLimbTrees;

/**
 * A245149 Number of n-node unlabeled rooted trees with thickening limbs and root outdegree (branching factor) 9.
 * @author Gregory Morse
 */
public class A245149 extends LambdaSequence {

  /** Construct the sequence. */
  public A245149() {
    super(10, new ThickeningLimbTrees().column(9));
  }
}
