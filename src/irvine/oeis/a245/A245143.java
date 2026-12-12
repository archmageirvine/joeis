package irvine.oeis.a245;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ThickeningLimbTrees;

/**
 * A245143 Number of n-node unlabeled rooted trees with thickening limbs and root outdegree (branching factor) 3.
 * @author Gregory Morse
 */
public class A245143 extends LambdaSequence {

  /** Construct the sequence. */
  public A245143() {
    super(4, new ThickeningLimbTrees().column(3));
  }
}
