package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LexicographicPairSumArray;

/**
 * A203893 Number of (n+1)X6 0..4 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) such that rows of b(i,j) and columns of c(i,j) are lexicographically nondecreasing.
 * @author Gregory Morse
 */
public class A203893 extends LambdaSequence {

  /** Construct the sequence. */
  public A203893() {
    this(new LexicographicPairSumArray(4));
  }

  private A203893(final LexicographicPairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 6));
  }
}
