package irvine.oeis.a198;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A198331 Matula-Goebel numbers of bicentral rooted trees.
 * @author Gregory Morse
 */
public class A198331 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A198331() {
    super(1, 1, n -> (new MatulaTree(n).diameter() & 1) != 0);
  }
}
