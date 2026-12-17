package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196048 External path length of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196048 extends LambdaSequence {

  /** Construct the sequence. */
  public A196048() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().filter(MatulaTree.Node::isLeaf).mapToLong(MatulaTree.Node::level).sum()));
  }
}
