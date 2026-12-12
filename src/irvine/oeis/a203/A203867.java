package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PairSumArray;

/**
 * A203867 Number of (n+1)X6 0..4 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A203867 extends LambdaSequence {

  /** Construct the sequence. */
  public A203867() {
    this(new PairSumArray(4, false));
  }

  private A203867(final PairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 6));
  }
}
