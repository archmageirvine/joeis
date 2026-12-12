package irvine.oeis.a291;

import irvine.oeis.IdentityTreeRootDegrees;
import irvine.oeis.LambdaSequence;

/**
 * A291532 Number of trees in all forests of (unlabeled) rooted identity trees with n vertices.
 * @author Gregory Morse
 */
public class A291532 extends LambdaSequence {

  /** Construct the sequence. */
  public A291532() {
    super(0, new IdentityTreeRootDegrees()::forestSizeSum);
  }
}
