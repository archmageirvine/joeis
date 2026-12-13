package irvine.oeis.a190;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QuotientWalks;

/**
 * A190075 Number of arrangements of 6 nonzero numbers x(i) in -n..n with the sum of div(x(i),x(i+1)), where div(a,b)=a/b produces the integer quotient implying a nonnegative remainder, equal to zero.
 * @author Gregory Morse
 */
public class A190075 extends LambdaSequence {

  /** Construct the sequence. */
  public A190075() {
    super(1, n -> new QuotientWalks(Math.toIntExact(n)).count(5));
  }
}
