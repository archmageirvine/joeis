package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A358592 Matula-Goebel numbers of rooted trees whose height, number of leaves, and number of internal (non-leaf) nodes are all equal.
 * @author Gregory Morse
 */
public class A358592 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A358592() {
    super(1, 1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.height() + 1 == t.leaves() && t.leaves() == t.internal();
    });
  }
}
