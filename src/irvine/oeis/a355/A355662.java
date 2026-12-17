package irvine.oeis.a355;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A355662 Smallest number of children of any vertex which has children, in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A355662 extends LambdaSequence {

  /** Construct the sequence. */
  public A355662() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().mapToInt(MatulaTree.Node::outdegree).filter(k -> k > 0).min().orElse(0)));
  }
}
