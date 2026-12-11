package irvine.oeis.a119;

import irvine.oeis.triangle.BoundedColumnGeneratingFunctionTriangle;

/**
 * A119914 Triangle read by rows: T(n,k) is number of ternary words of length n and having k runs of 0's of odd length (0 &lt;= k &lt;= ceiling(n/2); a run of 0's is a subsequence of consecutive 0's of maximal length).
 * @author Gregory Morse
 */
public class A119914 extends BoundedColumnGeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A119914() {
    super(new long[] {1, 0, 1}, new long[] {1, -2, 0, -1, -2}, n -> (n + 1) / 2);
  }
}
