package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PairSumArray;

/**
 * A203780 Number of (n+1) X 2 0..3 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) such that rows of b(i,j) and columns of c(i,j) are lexicographically nondecreasing.
 * @author Gregory Morse
 */
public class A203780 extends LambdaSequence {

  /** Construct the sequence. */
  public A203780() {
    this(new PairSumArray(3, true));
  }

  private A203780(final PairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 2));
  }
}
