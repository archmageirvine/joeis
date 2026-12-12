package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ThickeningLimbTrees;

/**
 * A245152 Number of n-node unlabeled rooted trees with thickening limbs.
 * @author Gregory Morse
 */
public class A245152 extends LambdaSequence {

  /** Construct the sequence. */
  public A245152() {
    super(1, new ThickeningLimbTrees()::total);
  }
}
