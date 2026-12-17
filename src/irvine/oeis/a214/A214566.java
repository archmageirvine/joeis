package irvine.oeis.a214;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214566 Number of star-vertices in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A214566 extends LambdaSequence {

  /** Construct the sequence. */
  public A214566() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return Z.valueOf(t.nodes().filter(v -> !v.isLeaf() && v.children().stream().allMatch(MatulaTree.Node::isLeaf)).count());
    });
  }
}
