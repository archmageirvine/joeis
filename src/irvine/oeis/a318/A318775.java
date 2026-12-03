package irvine.oeis.a318;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A318775 Triangle read by rows: T(0,0) = 1; T(n,k) = T(n-1,k) + 2 * T(n-5,k-1) for k = 0..floor(n/5); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A318775 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A318775() {
    super(1, 2, 5, 1);
  }
}
