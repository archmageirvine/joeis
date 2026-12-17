package irvine.oeis.a298;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A298534 Matula-Goebel numbers of rooted trees such that every branch of the root has the same number of leaves.
 * @author Gregory Morse
 */
public class A298534 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A298534() {
    super(1, 1, n -> new MatulaTree(n).root().children().stream().mapToLong(MatulaTree.Node::leaves).distinct().count() <= 1);
  }
}
