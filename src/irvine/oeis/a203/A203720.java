package irvine.oeis.a203;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotonePairSumArray;

/**
 * A203720 Number of (n+1)X(n+1) 0..2 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A203720 extends LambdaSequence {

  /** Construct the sequence. */
  public A203720() {
    this(new MonotonePairSumArray(2));
  }

  private A203720(final MonotonePairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), Math.toIntExact(n + 1)));
  }
}
