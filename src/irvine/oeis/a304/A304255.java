package irvine.oeis.a304;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A304255 Triangle read by rows: T(0,0) = 1; T(n,k) = 6*T(n-1,k) + T(n-2,k-1) for k = 0..floor(n/2); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A304255 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A304255() {
    super(6, 1, 2, 1);
  }
}
