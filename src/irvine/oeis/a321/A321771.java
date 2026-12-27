package irvine.oeis.a321;

import irvine.oeis.base.DigitMultisetSelector;

/**
 * A321771 Numbers whose digit product equals the number of their digits.
 * @author Gregory Morse
 */
public class A321771 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A321771() {
    super(1, true, DigitMultisetSelector::lengthProduct);
  }
}
