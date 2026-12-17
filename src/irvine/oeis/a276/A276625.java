package irvine.oeis.a276;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A276625 Finitary numbers. Matula-Goebel numbers of rooted identity trees.
 * @author Gregory Morse
 */
public class A276625 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A276625() {
    super(1, 1, n -> new MatulaTree(n).symmetryFactor().equals(Z.ONE));
  }
}
