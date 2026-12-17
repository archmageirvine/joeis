package irvine.oeis.a212;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.LambdaSequence;

/**
 * A212631 Number of dominating subsets of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A212631 extends LambdaSequence {

  /** Construct the sequence. */
  public A212631() {
    super(1, n -> MatulaTreePolynomial.DOMINATING.total(n));
  }
}
