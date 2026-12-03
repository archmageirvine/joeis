package irvine.oeis.a317;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A317054 Triangle read by rows: T(0,0) = 1; T(n,k) = T(n-1,k) + 10 * T(n-2,k-1) for k = 0..floor(n/2); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A317054 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A317054() {
    super(1, 10, 2, 1);
  }
}
