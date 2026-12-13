package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotonePairSumArray;

/**
 * A203943 Number of (n+1)X8 0..5 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A203943 extends LambdaSequence {

  /** Construct the sequence. */
  public A203943() {
    this(new MonotonePairSumArray(5));
  }

  private A203943(final MonotonePairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 8));
  }
}
