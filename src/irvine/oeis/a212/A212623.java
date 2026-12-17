package irvine.oeis.a212;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.a202.A202853;

/**
 * A212623 Irregular triangle read by rows: T(n,k) is the number of independent vertex subsets with k vertices of the rooted tree with Matula-Goebel number n (n&gt;=1, k&gt;=0).
 * @author Gregory Morse
 */
public class A212623 extends A202853 {

  /** Construct the sequence. */
  public A212623() {
    super(0, MatulaTreePolynomial.INDEPENDENT::polynomial);
  }
}
