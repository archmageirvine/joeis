package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196061 The multiplicative Wiener index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196061 extends LambdaSequence {

  /** Construct the sequence. */
  public A196061() {
    super(2, n -> new MatulaTree(n).distances().mapToObj(Z::valueOf).reduce(Z.ONE, Z::multiply));
  }
}
