package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A364960 Numbers k such that A005940(k) is either k itself or its descendant in Doudna-tree, A005940.
 * @author Gregory Morse
 */
public class A364960 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A364960() {
    super(1, 1, new LambdaSequence(1, Z::valueOf), v -> DoudnaTree.prefixLength(v.subtract(1), v) == DoudnaTree.depth(v));
  }
}
