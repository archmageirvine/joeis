package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358552 Node-height of the rooted tree with Matula-Goebel number n. Number of nodes in the longest path from root to leaf.
 * @author Gregory Morse
 */
public class A358552 extends LambdaSequence {

  /** Construct the sequence. */
  public A358552() {
    super(1, n -> Z.valueOf(new MatulaTree(n).height() + 1));
  }
}
