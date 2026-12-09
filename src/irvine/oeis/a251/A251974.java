package irvine.oeis.a251;

import irvine.oeis.MonotoneWindowSumArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A251974 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with nondecreasing sum of every two consecutive values in every row and column.
 * row and column.
 * @author Gregory Morse
 */
public class A251974 extends LambdaArray {

  /** Construct the sequence. */
  public A251974() {
    super(1, 1, 1, -1, (n, k) -> MonotoneWindowSumArrays.count(n + 1, k + 1, 2, 3));
  }
}
