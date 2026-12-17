package irvine.oeis.a052;

import irvine.oeis.tree.ColoredIdentityTreeSequence;

/**
 * A052797 Number of rooted identity trees with n nodes and 5-colored non-root nodes.
 * @author Sean A. Irvine
 */
public class A052797 extends ColoredIdentityTreeSequence {

  /** Construct the sequence. */
  public A052797() {
    super(0, 1, 5);
  }
}
