package irvine.oeis.a204;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PairSumArray;

/**
 * A204650 Number of (n+1) X 8 0..1 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A204650 extends LambdaSequence {

  /** Construct the sequence. */
  public A204650() {
    this(new PairSumArray(1, false));
  }

  private A204650(final PairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), 8));
  }
}
