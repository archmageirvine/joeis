package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184161 Number of subtrees in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184161 extends LambdaSequence {

  /** Construct the sequence. */
  public A184161() {
    super(1, n -> new MatulaTree(n).nodes().map(MatulaTree.Node::subtrees).reduce(Z.ZERO, Z::add));
  }
}
