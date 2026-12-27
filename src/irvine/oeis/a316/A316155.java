package irvine.oeis.a316;

import irvine.oeis.base.DigitMultisetSelector;

/**
 * A316155 Numbers with additive persistence = 4 and digits in nondecreasing order.
 * @author Gregory Morse
 */
public class A316155 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A316155() {
    super(1, false, DigitMultisetSelector::persistenceFour);
  }
}
