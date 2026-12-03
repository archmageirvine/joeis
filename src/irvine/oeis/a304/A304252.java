package irvine.oeis.a304;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A304252 Triangle read by rows: T(0,0) = 1; T(n,k) = T(n-1,k) + 6*T(n-2,k-1) for k = 0..floor(n/2); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A304252 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A304252() {
    super(1, 6, 2, 1);
  }
}
