package irvine.oeis.a317;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A317500 Triangle read by rows: T(0,0) = 1; T(n,k) = T(n-1,k) + 2 * T(n-4,k-1) for k = 0..floor(n/4); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A317500 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A317500() {
    super(1, 2, 4, 1);
  }
}
