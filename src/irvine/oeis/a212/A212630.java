package irvine.oeis.a212;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.a202.A202853;

/**
 * A212630 Irregular triangle read by rows: T(n,k) is the number of dominating subsets with k vertices of the rooted tree with Matula-Goebel number n (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A212630 extends A202853 {

  /** Construct the sequence. */
  public A212630() {
    super(1, MatulaTreePolynomial.DOMINATING::polynomial);
  }
}
