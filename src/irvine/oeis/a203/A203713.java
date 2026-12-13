package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LexicographicPairSumArray;

/**
 * A203713 Number of (n+1)X5 0..5 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) such that rows of b(i,j) and columns of c(i,j) are lexicographically nondecreasing.
 * @author Gregory Morse
 */
public class A203713 extends LambdaSequence {

  /** Construct the sequence. */
  public A203713() {
    this(new LexicographicPairSumArray(5));
  }

  private A203713(final LexicographicPairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 5));
  }
}
