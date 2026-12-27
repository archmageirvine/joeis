package irvine.oeis.a119;

import irvine.oeis.a000.A000045;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;

/**
 * A119801 Decimal representation of continued fraction 1, 1, 2, 3, 5, 8, 13 ... (Fibonacci[n]).
 * @author Gregory Morse
 */
public class A119801 extends DecimalExpansionFromContinuedFractionSequence {

  /** Construct the sequence. */
  public A119801() {
    super(1, new A000045().skip());
  }
}
