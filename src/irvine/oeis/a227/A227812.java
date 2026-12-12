package irvine.oeis.a227;

import irvine.oeis.IdentityTreeRootDegrees;
import irvine.oeis.LambdaSequence;

/**
 * A227812 Number of rooted identity trees with n nodes and exactly 8 subtrees from the root.
 * @author Gregory Morse
 */
public class A227812 extends LambdaSequence {

  /** Construct the sequence. */
  public A227812() {
    super(30, new IdentityTreeRootDegrees(8).column(8));
  }
}
