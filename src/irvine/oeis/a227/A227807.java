package irvine.oeis.a227;

import irvine.oeis.IdentityTreeRootDegrees;
import irvine.oeis.LambdaSequence;

/**
 * A227807 Number of rooted identity trees with n nodes and exactly 3 subtrees from the root.
 * @author Gregory Morse
 */
public class A227807 extends LambdaSequence {

  /** Construct the sequence. */
  public A227807() {
    super(7, new IdentityTreeRootDegrees(3).column(3));
  }
}
