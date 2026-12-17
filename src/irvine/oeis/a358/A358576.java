package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A358576 Matula-Goebel numbers of rooted trees whose node-height equals their number of internal (non-leaf) nodes.
 * @author Gregory Morse
 */
public class A358576 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A358576() {
    super(1, 1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.height() + 1 == t.internal();
    });
  }
}
