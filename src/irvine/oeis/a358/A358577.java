package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A358577 Matula-Goebel numbers of "square" rooted trees, i.e., whose height equals their number of leaves.
 * @author Gregory Morse
 */
public class A358577 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A358577() {
    super(1, 1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.height() + 1 == t.leaves();
    });
  }
}
