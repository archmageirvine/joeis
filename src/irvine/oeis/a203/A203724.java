package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PairSumArray;

/**
 * A203724 Number of (n+1)X5 0..2 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A203724 extends LambdaSequence {

  /** Construct the sequence. */
  public A203724() {
    this(new PairSumArray(2, false));
  }

  private A203724(final PairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 5));
  }
}
