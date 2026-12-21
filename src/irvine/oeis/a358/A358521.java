package irvine.oeis.a358;

import irvine.oeis.CompositionParts;
import irvine.oeis.FilterSequence;
import irvine.oeis.StandardOrderedTree;
import irvine.oeis.a000.A000027;

/**
 * A358521 Sorted list of positions of first appearances in the sequence of Matula-Goebel numbers of standard ordered trees (A358506).
 * @author Gregory Morse
 */
public class A358521 extends FilterSequence {

  /** Construct the sequence. */
  public A358521() {
    super(1, new A000027(), n -> StandardOrderedTree.every(n, p -> CompositionParts.decreasing(p, false)));
  }
}
