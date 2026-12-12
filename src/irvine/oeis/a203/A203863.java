package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PairSumArray;

/**
 * A203863 Number of (n+1)X2 0..4 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A203863 extends LambdaSequence {

  /** Construct the sequence. */
  public A203863() {
    this(new PairSumArray(4, false));
  }

  private A203863(final PairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 2));
  }
}
