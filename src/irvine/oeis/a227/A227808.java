package irvine.oeis.a227;

import irvine.oeis.IdentityTreeRootDegrees;
import irvine.oeis.LambdaSequence;

/**
 * A227808 Number of rooted identity trees with n nodes and exactly 4 subtrees from the root.
 * @author Gregory Morse
 */
public class A227808 extends LambdaSequence {

  /** Construct the sequence. */
  public A227808() {
    super(11, new IdentityTreeRootDegrees(4).column(4));
  }
}
