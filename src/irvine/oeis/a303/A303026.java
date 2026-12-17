package irvine.oeis.a303;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A303026 Matula-Goebel numbers of series-reduced anti-binary (no unary or binary branchings) rooted trees.
 * @author Gregory Morse
 */
public class A303026 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A303026() {
    super(1, 1, n -> new MatulaTree(n).nodes().allMatch(v -> v.isLeaf() || v.outdegree() >= 3));
  }
}
