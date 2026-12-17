package irvine.oeis.a324;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A324970 Matula-Goebel numbers of rooted identity trees where not all terminal subtrees are different.
 * @author Gregory Morse
 */
public class A324970 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A324970() {
    super(1, 1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.symmetryFactor().equals(Z.ONE) && t.nodes().filter(v -> !v.isLeaf()).mapToLong(MatulaTree.Node::number).distinct().count() < t.internal();
    });
  }
}
