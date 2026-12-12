package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LexicographicPairSumArray;

/**
 * A203957 Number of (n+1)X(n+1) 0..2 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) such that rows of b(i,j) and columns of c(i,j) are lexicographically nondecreasing.
 * @author Gregory Morse
 */
public class A203957 extends LambdaSequence {

  /** Construct the sequence. */
  public A203957() {
    this(new LexicographicPairSumArray(2));
  }

  private A203957(final LexicographicPairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), Math.toIntExact(n + 1)));
  }
}
