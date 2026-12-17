package irvine.oeis.a292;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A292050 Matula-Goebel numbers of semi-binary rooted trees.
 * @author Gregory Morse
 */
public class A292050 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A292050() {
    super(1, 1, n -> new MatulaTree(n).nodes().allMatch(v -> v.outdegree() <= 2));
  }
}
