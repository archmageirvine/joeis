package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A346695 Numbers with more divisors than digits in their binary representation.
 * @author Gregory Morse
 */
public class A346695 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A346695() {
    super(1, 1, n -> Functions.SIGMA0.l(n) > Long.SIZE - Long.numberOfLeadingZeros(n));
  }
}
