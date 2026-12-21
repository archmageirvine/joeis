package irvine.oeis.a396;

import irvine.oeis.triangle.LagrangeIterationArray;

/**
 * A396429 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = [x^n] F_k(x)/x and F_k(x) is the k-th iteration of x*G3(x)^2 with G3(x) = 1 + x*G3(x)^3.
 * @author Gregory Morse
 */
public class A396429 extends LagrangeIterationArray {

  /** Construct the sequence. */
  public A396429() {
    super(3, 2, 2, false);
  }
}
