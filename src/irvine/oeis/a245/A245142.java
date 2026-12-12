package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ThickeningLimbTrees;

/**
 * A245142 Number of n-node unlabeled rooted trees with thickening limbs and root outdegree (branching factor) 2.
 * @author Gregory Morse
 */
public class A245142 extends LambdaSequence {

  /** Construct the sequence. */
  public A245142() {
    super(3, new ThickeningLimbTrees().column(2));
  }
}
