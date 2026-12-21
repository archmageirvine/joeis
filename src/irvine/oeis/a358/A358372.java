package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.StandardOrderedTree;

/**
 * A358372 Number of nodes in the n-th standard ordered rooted tree.
 * @author Gregory Morse
 */
public class A358372 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A358372() {
    super(1, 0, p -> Z.valueOf(StandardOrderedTree.count(p, 1, 1)));
  }
}
