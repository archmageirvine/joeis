package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ThickeningLimbTrees;

/**
 * A245145 Number of n-node unlabeled rooted trees with thickening limbs and root outdegree (branching factor) 5.
 * @author Gregory Morse
 */
public class A245145 extends LambdaSequence {

  /** Construct the sequence. */
  public A245145() {
    super(6, new ThickeningLimbTrees().column(5));
  }
}
