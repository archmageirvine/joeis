package irvine.oeis.a227;

import irvine.oeis.IdentityTreeRootDegrees;
import irvine.oeis.LambdaSequence;

/**
 * A227813 Number of rooted identity trees with n nodes and exactly 9 subtrees from the root.
 * @author Gregory Morse
 */
public class A227813 extends LambdaSequence {

  /** Construct the sequence. */
  public A227813() {
    super(36, new IdentityTreeRootDegrees(9).column(9));
  }
}
