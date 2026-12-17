package irvine.oeis.a206;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.oeis.a202.A202853;

/**
 * A206491 Irregular triangle read by rows: T(n,k) is the number of root subtrees with k nodes in the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A206491 extends A202853 {

  /** Construct the sequence. */
  public A206491() {
    super(1, n -> MatulaTreePolynomial.SUBTREE.polynomial(n, true));
  }
}
