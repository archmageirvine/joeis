package irvine.oeis.a212;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A212625 Number of vertices in the largest independent vertex subset of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A212625 extends LambdaSequence {

  /** Construct the sequence. */
  public A212625() {
    super(1, n -> Z.valueOf(MatulaTreePolynomial.INDEPENDENT.polynomial(n).degree()));
  }
}
