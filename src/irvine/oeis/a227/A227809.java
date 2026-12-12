package irvine.oeis.a227;

import irvine.oeis.IdentityTreeRootDegrees;
import irvine.oeis.LambdaSequence;

/**
 * A227809 Number of rooted identity trees with n nodes and exactly 5 subtrees from the root.
 * @author Gregory Morse
 */
public class A227809 extends LambdaSequence {

  /** Construct the sequence. */
  public A227809() {
    super(15, new IdentityTreeRootDegrees(5).column(5));
  }
}
