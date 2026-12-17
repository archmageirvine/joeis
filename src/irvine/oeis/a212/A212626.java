package irvine.oeis.a212;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.LambdaSequence;

/**
 * A212626 Number of largest independent vertex subsets of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A212626 extends LambdaSequence {

  /** Construct the sequence. */
  public A212626() {
    super(1, n -> MatulaTreePolynomial.INDEPENDENT.polynomial(n).leadingCoeff());
  }
}
