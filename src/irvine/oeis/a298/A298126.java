package irvine.oeis.a298;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A298126 Matula-Goebel numbers of rooted trees in which all outdegrees are even.
 * @author Gregory Morse
 */
public class A298126 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A298126() {
    super(1, 1, n -> new MatulaTree(n).nodes().allMatch(v -> (v.outdegree() & 1) == 0));
  }
}
