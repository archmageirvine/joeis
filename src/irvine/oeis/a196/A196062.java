package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196062 Number of leaf-parents of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196062 extends LambdaSequence {

  /** Construct the sequence. */
  public A196062() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().filter(v -> v.children().stream().anyMatch(MatulaTree.Node::isLeaf)).count()));
  }
}
