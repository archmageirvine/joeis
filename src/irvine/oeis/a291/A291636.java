package irvine.oeis.a291;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A291636 Matula-Goebel numbers of lone-child-avoiding rooted trees.
 * @author Gregory Morse
 */
public class A291636 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A291636() {
    super(1, 1, n -> new MatulaTree(n).nodes().noneMatch(v -> v.outdegree() == 1));
  }
}
