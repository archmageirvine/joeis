package irvine.oeis.a190;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QuotientWalks;

/**
 * A190066 Number of arrangements of n+1 nonzero numbers x(i) in -4..4 with the sum of div(x(i),x(i+1)), where div(a,b)=a/b produces the integer quotient implying a nonnegative remainder, equal to zero.
 * @author Gregory Morse
 */
public class A190066 extends LambdaSequence {

  /** Construct the sequence. */
  public A190066() {
    super(1, new QuotientWalks(4)::count);
  }
}
