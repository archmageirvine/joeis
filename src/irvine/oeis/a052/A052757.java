package irvine.oeis.a052;

import irvine.oeis.tree.ColoredIdentityTreeSequence;

/**
 * A052757 Number of rooted identity trees with n nodes and 3-colored non-root nodes.
 * @author Sean A. Irvine
 */
public class A052757 extends ColoredIdentityTreeSequence {

  /** Construct the sequence. */
  public A052757() {
    super(0, 1, 3);
  }
}
