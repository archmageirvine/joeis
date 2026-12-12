package irvine.oeis.a120;

import irvine.oeis.triangle.BoundedColumnGeneratingFunctionTriangle;

/**
 * A120924 Triangle read by rows: T(n,k) is the number of ternary words of length n on {0,1,2}, having k isolated 0's (n &gt;= 0, k &gt;= 0).
 * @author Gregory Morse
 */
public class A120924 extends BoundedColumnGeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A120924() {
    super(new long[] {1, -1, 1, 1, -1}, new long[] {1, -3, 0, 2, -2, 0, -2, 2}, n -> (n + 1) / 2);
  }
}
