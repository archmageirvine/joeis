package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A358727 Matula-Goebel numbers of rooted trees with greater number of leaves (width) than node-height.
 * @author Gregory Morse
 */
public class A358727 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A358727() {
    super(1, 1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.leaves() > t.height() + 1;
    });
  }
}
