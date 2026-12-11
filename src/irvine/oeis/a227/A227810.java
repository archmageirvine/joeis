package irvine.oeis.a227;

import irvine.oeis.IdentityTreeRootDegrees;
import irvine.oeis.LambdaSequence;

/**
 * A227810 Number of rooted identity trees with n nodes and exactly 6 subtrees from the root.
 * @author Gregory Morse
 */
public class A227810 extends LambdaSequence {

  /** Construct the sequence. */
  public A227810() {
    super(20, new IdentityTreeRootDegrees(6).column(6));
  }
}
