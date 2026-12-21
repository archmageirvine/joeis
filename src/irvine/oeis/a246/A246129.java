package irvine.oeis.a246;

import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;

/**
 * A246129 Decimal expansion of the number whose continued fraction is given by A246127 (limiting block extension of an infinite Fibonacci word).
 * @author Gregory Morse
 */
public class A246129 extends DecimalExpansionFromContinuedFractionSequence {

  /** Construct the sequence. */
  public A246129() {
    super(1, new A246127());
  }
}
