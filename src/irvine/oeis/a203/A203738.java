package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PairSumArray;

/**
 * A203738 Number of (n+1)X6 0..3 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A203738 extends LambdaSequence {

  /** Construct the sequence. */
  public A203738() {
    this(new PairSumArray(3, false));
  }

  private A203738(final PairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 6));
  }
}
