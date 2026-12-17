package irvine.oeis.a206;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206483 The matching number of the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A206483 extends LambdaSequence {

  /** Construct the sequence. */
  public A206483() {
    super(1, n -> Z.valueOf(MatulaTreePolynomial.MATCHING.polynomial(n).degree()));
  }
}
