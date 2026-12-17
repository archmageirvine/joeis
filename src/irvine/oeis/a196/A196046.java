package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196046 Maximum vertex-degree in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196046 extends LambdaSequence {

  /** Construct the sequence. */
  public A196046() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().mapToInt(MatulaTree.Node::degree).max().getAsInt()));
  }
}
