package irvine.oeis.a204;

import irvine.oeis.MonotonePairSumArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A204339 T(n,k)=Number of (n+1)X(k+1) 0..7 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A204339 extends LambdaArray {

  /** Construct the sequence. */
  public A204339() {
    this(new MonotonePairSumArray(7));
  }

  private A204339(final MonotonePairSumArray counts) {
    super(1, 1, 1, -1, (n, k) -> counts.get(n + 1, k + 1));
  }
}
