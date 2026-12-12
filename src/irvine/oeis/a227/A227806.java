package irvine.oeis.a227;

import irvine.oeis.IdentityTreeRootDegrees;
import irvine.oeis.LambdaSequence;

/**
 * A227806 Number of rooted identity trees with n nodes and exactly 2 subtrees from the root.
 * @author Gregory Morse
 */
public class A227806 extends LambdaSequence {

  /** Construct the sequence. */
  public A227806() {
    super(4, new IdentityTreeRootDegrees(2).column(2));
  }
}
