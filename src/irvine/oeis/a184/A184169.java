package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184169 Maximum escape distance over the vertices of the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184169 extends LambdaSequence {

  /** Construct the sequence. */
  public A184169() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().mapToInt(MatulaTree.Node::escape).max().getAsInt()));
  }
}
