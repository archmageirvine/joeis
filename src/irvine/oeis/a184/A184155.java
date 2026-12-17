package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A184155 The Matula-Goebel number of rooted trees having all leaves at the same level.
 * @author Gregory Morse
 */
public class A184155 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A184155() {
    super(1, 1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.height() == t.root().escape();
    });
  }
}
