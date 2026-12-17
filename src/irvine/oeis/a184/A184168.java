package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184168 Sum of escape distances of all vertices in the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184168 extends LambdaSequence {

  /** Construct the sequence. */
  public A184168() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().mapToLong(MatulaTree.Node::escape).sum()));
  }
}
