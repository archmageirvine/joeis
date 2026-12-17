package irvine.oeis.a347;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.LambdaSequence;

/**
 * A347967 Number of maximum matchings in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A347967 extends LambdaSequence {

  /** Construct the sequence. */
  public A347967() {
    super(1, n -> MatulaTreePolynomial.MATCHING.polynomial(n).leadingCoeff());
  }
}
