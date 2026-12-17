package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196055 The terminal Wiener index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196055 extends LambdaSequence {

  /** Construct the sequence. */
  public A196055() {
    super(1, n -> Z.valueOf(new MatulaTree(n).distances(v -> v.degree() == 1).asLongStream().sum()));
  }
}
