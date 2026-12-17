package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A358731 Matula-Goebel numbers of rooted trees whose number of nodes is one more than their node-height.
 * @author Gregory Morse
 */
public class A358731 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A358731() {
    super(1, 1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.size() == t.height() + 2;
    });
  }
}
