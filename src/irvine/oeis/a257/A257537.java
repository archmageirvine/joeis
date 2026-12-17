package irvine.oeis.a257;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A257537 Number of subtrees with at least one edge of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A257537 extends LambdaSequence {

  /** Construct the sequence. */
  public A257537() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.nodes().map(MatulaTree.Node::subtrees).reduce(Z.ZERO, Z::add).subtract(t.size());
    });
  }
}
