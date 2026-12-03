package irvine.oeis.a317;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A317502 Triangle read by rows: T(0,0) = 1; T(n,k) = 3 T(n-1,k) - 2 * T(n-3,k-1) for k = 0..floor(n/3); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A317502 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A317502() {
    super(3, -2, 3, 1);
  }
}
