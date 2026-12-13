package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PairSumArray;

/**
 * A203938 Number of (n+1)X3 0..5 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A203938 extends LambdaSequence {

  /** Construct the sequence. */
  public A203938() {
    this(new PairSumArray(5, false));
  }

  private A203938(final PairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 3));
  }
}
