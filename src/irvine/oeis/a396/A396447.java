package irvine.oeis.a396;

import irvine.oeis.triangle.LagrangeIterationArray;

/**
 * A396447 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where A(n,k) = [x^n] (F_k(x)/x)^(1/2) and F_k(x) is the k-th iteration of x*G4(x)^2 with G4(x) = 1 + x*G4(x)^4.
 * @author Gregory Morse
 */
public class A396447 extends LagrangeIterationArray {

  /** Construct the sequence. */
  public A396447() {
    super(4, 2, 1, false);
  }
}
