package irvine.oeis.a212;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.LambdaSequence;

/**
 * A212629 Number of vertices in all maximal independent vertex subsets in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A212629 extends LambdaSequence {

  /** Construct the sequence. */
  public A212629() {
    super(1, n -> MatulaTreePolynomial.MAXIMAL_INDEPENDENT.totalSize(n));
  }
}
