package irvine.oeis.a184;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.LambdaSequence;

/**
 * A184165 Number of independent (vertex) subsets in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184165 extends LambdaSequence {

  /** Construct the sequence. */
  public A184165() {
    super(1, n -> MatulaTreePolynomial.INDEPENDENT.total(n));
  }
}
