package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A358725 Matula-Goebel numbers of rooted trees with a greater number of internal (non-leaf) vertices than edge-height.
 * @author Gregory Morse
 */
public class A358725 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A358725() {
    super(1, 1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.internal() > t.height();
    });
  }
}
