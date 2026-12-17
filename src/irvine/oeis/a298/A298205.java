package irvine.oeis.a298;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A298205 Matula-Goebel numbers of rooted trees in which all outdegrees are either 0, 1, or 3.
 * @author Gregory Morse
 */
public class A298205 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A298205() {
    super(1, 1, n -> new MatulaTree(n).nodes().allMatch(v -> v.outdegree() <= 1 || v.outdegree() == 3));
  }
}
