package irvine.oeis.a302;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A302747 Triangle read by rows: T(0,0) = 1; T(n,k) = -2*T(n-1,k) + 3*T(n-2,k-1) for 0 &lt;= k &lt;= floor(n/2); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A302747 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A302747() {
    super(-2, 3, 2, 1);
  }
}
