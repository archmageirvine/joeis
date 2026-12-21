package irvine.oeis.a358;

import irvine.oeis.FilterSequence;
import irvine.oeis.StandardOrderedTree;
import irvine.oeis.a000.A000027;

/**
 * A358375 Numbers k such that the k-th standard ordered rooted tree is binary.
 * @author Gregory Morse
 */
public class A358375 extends FilterSequence {

  /** Construct the sequence. */
  public A358375() {
    super(1, new A000027(), n -> StandardOrderedTree.every(n, p -> p.length == 0 || p.length == 2));
  }
}
