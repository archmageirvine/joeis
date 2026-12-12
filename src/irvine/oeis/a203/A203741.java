package irvine.oeis.a203;

import irvine.oeis.MonotonePairSumArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A203741 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A203741 extends LambdaArray {

  /** Construct the sequence. */
  public A203741() {
    this(new MonotonePairSumArray(3));
  }

  private A203741(final MonotonePairSumArray counts) {
    super(1, 1, 1, -1, (n, k) -> counts.get(n + 1, k + 1));
  }
}
