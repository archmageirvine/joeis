package irvine.oeis.a358;

import irvine.oeis.CompositionParts;
import irvine.oeis.FilterSequence;
import irvine.oeis.StandardOrderedTree;
import irvine.oeis.a000.A000027;

/**
 * A358377 Numbers k such that the k-th standard ordered rooted tree is a generalized Bethe tree (counted by A003238).
 * @author Gregory Morse
 */
public class A358377 extends FilterSequence {

  /** Construct the sequence. */
  public A358377() {
    super(1, new A000027(), n -> StandardOrderedTree.every(n, CompositionParts::allEqual));
  }
}
