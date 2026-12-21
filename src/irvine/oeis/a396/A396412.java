package irvine.oeis.a396;

import irvine.oeis.triangle.LagrangeIterationArray;

/**
 * A396412 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = [x^n] F_k(x)/x and F_k(x) is the k-th iteration of x*G3(x) with G3(x) = 1 + x*G3(x)^3.
 * @author Gregory Morse
 */
public class A396412 extends LagrangeIterationArray {

  /** Construct the sequence. */
  public A396412() {
    super(3, 1, 1, false);
  }
}
