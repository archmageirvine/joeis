package irvine.oeis.a396;

import irvine.oeis.triangle.LagrangeIterationArray;

/**
 * A396431 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = [x^n] F_k(x)/x and F_k(x) is the k-th iteration of x*G4(x)^3 with G4(x) = 1 + x*G4(x)^4.
 * @author Gregory Morse
 */
public class A396431 extends LagrangeIterationArray {

  /** Construct the sequence. */
  public A396431() {
    super(4, 3, 3, false);
  }
}
