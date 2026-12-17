package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196051 The Wiener index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196051 extends LambdaSequence {

  /** Construct the sequence. */
  public A196051() {
    super(1, n -> Z.valueOf(new MatulaTree(n).distances().asLongStream().sum()));
  }
}
