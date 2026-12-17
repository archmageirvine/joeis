package irvine.oeis.a298;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A298536 Matula-Goebel numbers of rooted trees such that every branch of the root has a different number of leaves.
 * @author Gregory Morse
 */
public class A298536 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A298536() {
    super(1, 1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.root().children().stream().mapToLong(MatulaTree.Node::leaves).distinct().count() == t.root().outdegree();
    });
  }
}
