package irvine.oeis.a264;

import irvine.math.predicate.SumOfTwoPositiveSquares;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003136;

/**
 * A264732 L\u00f6schian numbers (A003136) which are the sum of 2 nonzero squares.
 * @author Gregory Morse
 */
public class A264732 extends FilterSequence {

  /** Construct the sequence. */
  public A264732() {
    super(1, new A003136(), new SumOfTwoPositiveSquares()::is);
  }
}
