package irvine.oeis.a119;

import irvine.oeis.a000.A000108;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;

/**
 * A119822 Decimal representation of continued fraction 1, 2, 5, 14, 42, ... (Catalan numbers).
 * @author Gregory Morse
 */
public class A119822 extends DecimalExpansionFromContinuedFractionSequence {

  /** Construct the sequence. */
  public A119822() {
    super(1, new A000108().skip());
  }
}
