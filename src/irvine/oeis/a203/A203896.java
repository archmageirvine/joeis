package irvine.oeis.a203;

import irvine.oeis.LexicographicPairSumArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A203896 T(n,k)=Number of (n+1)X(k+1) 0..4 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) such that rows of b(i,j) and columns of c(i,j) are lexicographically nondecreasing.
 * @author Gregory Morse
 */
public class A203896 extends LambdaArray {

  /** Construct the sequence. */
  public A203896() {
    this(new LexicographicPairSumArray(4));
  }

  private A203896(final LexicographicPairSumArray counts) {
    super(1, 1, 1, -1, (n, k) -> counts.get(n + 1, k + 1));
  }
}
