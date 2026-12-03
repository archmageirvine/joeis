package irvine.oeis.a317;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A317016 Triangle read by rows: T(0,0) = 1; T(n,k) = T(n-1,k) + 7 * T(n-2,k-1) for k = 0..floor(n/2). T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A317016 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A317016() {
    super(1, 7, 2, 1);
  }
}
