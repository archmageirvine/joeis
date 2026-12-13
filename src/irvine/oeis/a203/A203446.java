package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PairSumArray;

/**
 * A203446 Number of (n+1) X 3 0..1 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) such that rows of b(i,j) and columns of c(i,j) are lexicographically nondecreasing.
 * @author Gregory Morse
 */
public class A203446 extends LambdaSequence {

  /** Construct the sequence. */
  public A203446() {
    this(new PairSumArray(1, true));
  }

  private A203446(final PairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 3));
  }
}
