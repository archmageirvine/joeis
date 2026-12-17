package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A358578 Matula-Goebel numbers of rooted trees whose number of leaves equals their number of internal (non-leaf) nodes.
 * @author Gregory Morse
 */
public class A358578 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A358578() {
    super(1, 1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.leaves() == t.internal();
    });
  }
}
