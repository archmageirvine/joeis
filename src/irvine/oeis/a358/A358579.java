package irvine.oeis.a358;

import irvine.oeis.FilterSequence;
import irvine.oeis.StandardOrderedTree;
import irvine.oeis.a000.A000027;

/**
 * A358579 Numbers k such that the k-th standard ordered rooted tree has the same number of leaves as internal (non-leaf) nodes.
 * @author Gregory Morse
 */
public class A358579 extends FilterSequence {

  /** Construct the sequence. */
  public A358579() {
    super(1, new A000027(), n -> StandardOrderedTree.count(StandardOrderedTree.branches(n), 1, -1) == 0);
  }
}
