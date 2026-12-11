package irvine.oeis.a227;

import irvine.oeis.IdentityTreeRootDegrees;
import irvine.oeis.LambdaSequence;

/**
 * A227811 Number of rooted identity trees with n nodes and exactly 7 subtrees from the root.
 * @author Gregory Morse
 */
public class A227811 extends LambdaSequence {

  /** Construct the sequence. */
  public A227811() {
    super(25, new IdentityTreeRootDegrees(7).column(7));
  }
}
