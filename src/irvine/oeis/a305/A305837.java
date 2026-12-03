package irvine.oeis.a305;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A305837 Triangle read by rows: T(0,0) = 1; T(n,k) = 5*T(n-1,k) + T(n-2,k-1) for k = 0..floor(n/2); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A305837 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A305837() {
    super(5, 1, 2, 1);
  }
}
