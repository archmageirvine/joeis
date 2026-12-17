package irvine.oeis.a348;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348959 Childless terminal Wiener index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A348959 extends LambdaSequence {

  /** Construct the sequence. */
  public A348959() {
    super(1, n -> Z.valueOf(new MatulaTree(n).distances(MatulaTree.Node::isLeaf).asLongStream().sum()));
  }
}
