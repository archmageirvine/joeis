package irvine.oeis.a206;

import irvine.math.graph.MatulaTree;
import irvine.oeis.LambdaSequence;

/**
 * A206493 Product, over all vertices v of the rooted tree with Matula-Goebel number n, of the number of vertices in the subtree with root v.
 * @author Gregory Morse
 */
public class A206493 extends LambdaSequence {

  /** Construct the sequence. */
  public A206493() {
    super(1, n -> new MatulaTree(n).treeFactorial());
  }
}
