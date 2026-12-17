package irvine.oeis.a213;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.a202.A202853;

/**
 * A213670 Irregular triangle read by rows: a(n,k) is the number of vertex subsets of the rooted tree with Matula-Goebel number n having k components in the induced subgraph (n&gt;=1, k&gt;=0).
 * @author Gregory Morse
 */
public class A213670 extends A202853 {

  /** Construct the sequence. */
  public A213670() {
    super(0, MatulaTreePolynomial.COMPONENTS::polynomial);
  }
}
