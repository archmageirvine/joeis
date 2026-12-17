package irvine.oeis.a198;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A198330 Matula-Goebel numbers of central rooted trees.
 * @author Gregory Morse
 */
public class A198330 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A198330() {
    super(1, 1, n -> (new MatulaTree(n).diameter() & 1) == 0);
  }
}
