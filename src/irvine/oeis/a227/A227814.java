package irvine.oeis.a227;

import irvine.oeis.IdentityTreeRootDegrees;
import irvine.oeis.LambdaSequence;

/**
 * A227814 Number of rooted identity trees with n nodes and exactly 10 subtrees from the root.
 * @author Gregory Morse
 */
public class A227814 extends LambdaSequence {

  /** Construct the sequence. */
  public A227814() {
    super(42, new IdentityTreeRootDegrees(10).column(10));
  }
}
