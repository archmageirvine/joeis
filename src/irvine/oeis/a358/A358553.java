package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.StandardOrderedTree;

/**
 * A358553 Number of internal (non-leaf) nodes in the n-th standard ordered rooted tree.
 * @author Gregory Morse
 */
public class A358553 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A358553() {
    super(1, 0, p -> Z.valueOf(StandardOrderedTree.count(p, 0, 1)));
  }
}
