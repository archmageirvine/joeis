package irvine.oeis.a317;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A317028 Triangle read by rows: T(0,0) = 1; T(n,k) = 8 * T(n-1,k) + T(n-2,k-1) for k = 0..floor(n/2); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A317028 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A317028() {
    super(8, 1, 2, 1);
  }
}
