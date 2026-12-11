package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ThickeningLimbTrees;

/**
 * A245148 Number of n-node unlabeled rooted trees with thickening limbs and root outdegree (branching factor) 8.
 * @author Gregory Morse
 */
public class A245148 extends LambdaSequence {

  /** Construct the sequence. */
  public A245148() {
    super(9, new ThickeningLimbTrees().column(8));
  }
}
