package irvine.oeis.a396;

import irvine.oeis.triangle.LagrangeIterationArray;

/**
 * A396588 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = n! * [x^n] F_k(x)/x and F_k(x) is the k-th iteration of x*G(x) with G(x) = exp(x*G(x)^4).
 * @author Gregory Morse
 */
public class A396588 extends LagrangeIterationArray {

  /** Construct the sequence. */
  public A396588() {
    super(4, 1, 1, true);
  }
}
