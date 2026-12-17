package irvine.oeis.a324;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A324928 Matula-Goebel numbers of rooted trees of depth 3.
 * @author Gregory Morse
 */
public class A324928 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A324928() {
    super(1, 1, n -> new MatulaTree(n).height() == 3);
  }
}
