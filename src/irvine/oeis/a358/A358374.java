package irvine.oeis.a358;

import irvine.oeis.CompositionParts;
import irvine.oeis.FilterSequence;
import irvine.oeis.StandardOrderedTree;
import irvine.oeis.a000.A000027;

/**
 * A358374 Numbers k such that the k-th standard ordered rooted tree is an identity tree (counted by A032027).
 * @author Gregory Morse
 */
public class A358374 extends FilterSequence {

  /** Construct the sequence. */
  public A358374() {
    super(1, new A000027(), n -> StandardOrderedTree.every(n, CompositionParts::allDistinct));
  }
}
