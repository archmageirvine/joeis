package irvine.oeis.a203;

import irvine.oeis.LexicographicPairSumArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A203965 T(n,k) is the number of (n+1) X (k+1) 0..2 arrays with column and row pair sums b(i,j) = a(i,j) + a(i,j-1) and c(i,j) = a(i,j) + a(i-1,j) such that rows of b(i,j) and columns of c(i,j) are lexicographically nondecreasing.
 * @author Gregory Morse
 */
public class A203965 extends LambdaArray {

  /** Construct the sequence. */
  public A203965() {
    this(new LexicographicPairSumArray(2));
  }

  private A203965(final LexicographicPairSumArray counts) {
    super(1, 1, 1, -1, (n, k) -> counts.get(n + 1, k + 1));
  }
}
