package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ThickeningLimbTrees;

/**
 * A245147 Number of n-node unlabeled rooted trees with thickening limbs and root outdegree (branching factor) 7.
 * @author Gregory Morse
 */
public class A245147 extends LambdaSequence {

  /** Construct the sequence. */
  public A245147() {
    super(8, new ThickeningLimbTrees().column(7));
  }
}
