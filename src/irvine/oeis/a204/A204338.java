package irvine.oeis.a204;

import irvine.oeis.LambdaSequence;
import irvine.oeis.MonotonePairSumArray;

/**
 * A204338 Number of (n+1)X8 0..7 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A204338 extends LambdaSequence {

  /** Construct the sequence. */
  public A204338() {
    this(new MonotonePairSumArray(7));
  }

  private A204338(final MonotonePairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 8));
  }
}
