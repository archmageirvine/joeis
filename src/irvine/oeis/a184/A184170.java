package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184170 Number of vertices that have largest escape distance in the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184170 extends LambdaSequence {

  /** Construct the sequence. */
  public A184170() {
    super(1, n -> {
      final MatulaTree tree = new MatulaTree(n);
      final int max = tree.nodes().mapToInt(MatulaTree.Node::escape).max().getAsInt();
      return Z.valueOf(tree.nodes().filter(v -> v.escape() == max).count());
    });
  }
}
