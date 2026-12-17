package irvine.oeis.a212;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.LambdaSequence;

/**
 * A212628 Number of maximal independent vertex subsets in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A212628 extends LambdaSequence {

  /** Construct the sequence. */
  public A212628() {
    super(1, n -> MatulaTreePolynomial.MAXIMAL_INDEPENDENT.total(n));
  }
}
