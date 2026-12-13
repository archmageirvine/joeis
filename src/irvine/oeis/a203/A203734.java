package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PairSumArray;

/**
 * A203734 Number of (n+1)X2 0..3 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A203734 extends LambdaSequence {

  /** Construct the sequence. */
  public A203734() {
    this(new PairSumArray(3, false));
  }

  private A203734(final PairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 2));
  }
}
