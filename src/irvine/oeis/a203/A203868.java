package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotonePairSumArray;

/**
 * A203868 Number of (n+1)X7 0..4 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A203868 extends LambdaSequence {

  /** Construct the sequence. */
  public A203868() {
    this(new MonotonePairSumArray(4));
  }

  private A203868(final MonotonePairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 7));
  }
}
