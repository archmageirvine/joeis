package irvine.oeis.a190;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QuotientWalks;

/**
 * A190065 Number of arrangements of n+1 nonzero numbers x(i) in -3..3 with the sum of div(x(i),x(i+1)), where div(a,b)=a/b produces the integer quotient implying a nonnegative remainder, equal to zero.
 * @author Gregory Morse
 */
public class A190065 extends LambdaSequence {

  /** Construct the sequence. */
  public A190065() {
    super(1, new QuotientWalks(3)::count);
  }
}
