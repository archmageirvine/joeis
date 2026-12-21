package irvine.oeis.a245;

import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;

/**
 * A245976 Decimal expansion of the number whose continued fraction is given by A245920 (limit-reverse of an infinite Fibonacci word).
 * @author Gregory Morse
 */
public class A245976 extends DecimalExpansionFromContinuedFractionSequence {

  /** Construct the sequence. */
  public A245976() {
    super(1, new A245920());
  }
}
