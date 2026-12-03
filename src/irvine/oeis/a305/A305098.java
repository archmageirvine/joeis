package irvine.oeis.a305;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A305098 Triangle read by rows: T(0,0) = 1; T(n,k) = -T(n-1,k) + 2 T(n-2,k-1) for k = 0..floor(n/2); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A305098 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A305098() {
    super(-1, 2, 2, 1);
  }
}
