package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.StandardOrderedTree;

/**
 * A358371 Number of leaves in the n-th standard ordered rooted tree.
 * @author Gregory Morse
 */
public class A358371 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A358371() {
    super(1, 0, p -> Z.valueOf(StandardOrderedTree.count(p, 1, 0)));
  }
}
