package irvine.oeis.a318;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A318772 Triangle read by rows: T(0,0) = 1; T(n,k) = T(n-1,k) + 3 * T(n-4,k-1) for k = 0..floor(n/4); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A318772 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A318772() {
    super(1, 3, 4, 1);
  }
}
