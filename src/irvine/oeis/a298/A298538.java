package irvine.oeis.a298;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A298538 Matula-Goebel numbers of rooted trees such that every branch of the root has the same number of nodes.
 * @author Gregory Morse
 */
public class A298538 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A298538() {
    super(1, 1, n -> new MatulaTree(n).root().children().stream().mapToInt(MatulaTree.Node::size).distinct().count() <= 1);
  }
}
