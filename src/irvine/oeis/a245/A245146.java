package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ThickeningLimbTrees;

/**
 * A245146 Number of n-node unlabeled rooted trees with thickening limbs and root outdegree (branching factor) 6.
 * @author Gregory Morse
 */
public class A245146 extends LambdaSequence {

  /** Construct the sequence. */
  public A245146() {
    super(7, new ThickeningLimbTrees().column(6));
  }
}
