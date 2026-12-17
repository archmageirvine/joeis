package irvine.oeis.a343;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A343006 Internal path length of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A343006 extends LambdaSequence {

  /** Construct the sequence. */
  public A343006() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().filter(v -> !v.isLeaf()).mapToLong(MatulaTree.Node::level).sum()));
  }
}
