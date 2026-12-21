package irvine.oeis.a100;

import irvine.oeis.a000.A000142;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;

/**
 * A100608 Decimal expansion of the constant whose continued fraction representation is [0!; 1!, 2!, 3!, 4!, 5!, ...] (through all nonnegative integers).
 * @author Gregory Morse
 */
public class A100608 extends DecimalExpansionFromContinuedFractionSequence {

  /** Construct the sequence. */
  public A100608() {
    super(1, new A000142());
  }
}
