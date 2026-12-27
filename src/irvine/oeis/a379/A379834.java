package irvine.oeis.a379;

import irvine.oeis.base.DigitMultisetSelector;

/**
 * A379834 Positive integers with digits in nondescending order whose digit product is an integer power of their digit sum, given exponent &gt; 1.
 * @author Gregory Morse
 */
public class A379834 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A379834() {
    super(1, false, DigitMultisetSelector::powerPatterns);
  }
}
