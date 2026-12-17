package irvine.oeis.a355;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A355661 Largest number of children of any vertex in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A355661 extends LambdaSequence {

  /** Construct the sequence. */
  public A355661() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().mapToInt(MatulaTree.Node::outdegree).max().getAsInt()));
  }
}
