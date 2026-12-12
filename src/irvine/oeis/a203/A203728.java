package irvine.oeis.a203;

import irvine.oeis.MonotonePairSumArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A203728 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A203728 extends LambdaArray {

  /** Construct the sequence. */
  public A203728() {
    this(new MonotonePairSumArray(2));
  }

  private A203728(final MonotonePairSumArray counts) {
    super(1, 1, 1, -1, (n, k) -> counts.get(n + 1, k + 1));
  }
}
