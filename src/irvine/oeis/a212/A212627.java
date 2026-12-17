package irvine.oeis.a212;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.a202.A202853;

/**
 * A212627 Irregular triangle read by rows: T(n,k) is the number of maximal independent vertex subsets with k vertices of the rooted tree with Matula-Goebel number n (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A212627 extends A202853 {

  /** Construct the sequence. */
  public A212627() {
    super(1, MatulaTreePolynomial.MAXIMAL_INDEPENDENT::polynomial);
  }
}
