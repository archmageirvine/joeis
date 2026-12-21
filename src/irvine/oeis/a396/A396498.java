package irvine.oeis.a396;

import irvine.oeis.triangle.LagrangeIterationArray;

/**
 * A396498 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = n! * [x^n] F_k(x)/x and F_k(x) is the k-th iteration of x*G(x) with G(x) = exp(x*G(x)).
 * @author Gregory Morse
 */
public class A396498 extends LagrangeIterationArray {

  /** Construct the sequence. */
  public A396498() {
    super(1, 1, 1, true);
  }
}
