package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PairSumArray;

/**
 * A203960 Number of (n+1)X4 0..2 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) such that rows of b(i,j) and columns of c(i,j) are lexicographically nondecreasing.
 * @author Gregory Morse
 */
public class A203960 extends LambdaSequence {

  /** Construct the sequence. */
  public A203960() {
    this(new PairSumArray(2, true));
  }

  private A203960(final PairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 4));
  }
}
