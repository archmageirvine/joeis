package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ThickeningLimbTrees;

/**
 * A245144 Number of n-node unlabeled rooted trees with thickening limbs and root outdegree (branching factor) 4.
 * @author Gregory Morse
 */
public class A245144 extends LambdaSequence {

  /** Construct the sequence. */
  public A245144() {
    super(5, new ThickeningLimbTrees().column(4));
  }
}
