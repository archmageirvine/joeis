package irvine.oeis.a317;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A317495 Triangle read by rows: T(0,0) = 1; T(n,k) =2 * T(n-1,k) + T(n-3,k-1) for k = 0..floor(n/3); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A317495 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A317495() {
    super(2, 1, 3, 1);
  }
}
