package irvine.oeis.a189;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A189073 Triangle read by rows: T(n,k) is the number of inversions in k-compositions of n for n &gt;= 3, 2 &lt;= k &lt;= n-1.
 * &lt;= n-1.
 * @author Gregory Morse
 */
public class A189073 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A189073() {
    super(0, "1,-1,0", "1,-2,-3,0,3,3,2,3,0,-1,-1,-3,-3,-1,0");
    setOffset(3);
  }
}
