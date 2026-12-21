package irvine.oeis.a396;

import irvine.oeis.triangle.LagrangeIterationArray;

/**
 * A396502 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = n! * [x^n] (F_k(x)/x)^(1/2) and F_k(x) is the k-th iteration of x*G(x)^2 with G(x) = exp(x*G(x)^4).
 * @author Gregory Morse
 */
public class A396502 extends LagrangeIterationArray {

  /** Construct the sequence. */
  public A396502() {
    super(4, 2, 1, true);
  }
}
