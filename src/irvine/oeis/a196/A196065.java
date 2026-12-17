package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196065 The 1st multiplicative Zagreb index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196065 extends LambdaSequence {

  /** Construct the sequence. */
  public A196065() {
    super(1, n -> new MatulaTree(n).nodes().map(v -> Z.valueOf(v.degree()).square()).reduce(Z.ONE, Z::multiply));
  }
}
