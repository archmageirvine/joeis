package irvine.oeis.a163;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A163181 T(n,k) is the number of weak compositions of k into n parts no greater than (n-1) for n&gt;=1, 0&lt;=k&lt;=n(n-1).
 * @author Gregory Morse
 */
public class A163181 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A163181() {
    super(1, 1, n -> power(geometric(n), n));
  }
}
