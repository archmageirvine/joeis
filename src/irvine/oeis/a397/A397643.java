package irvine.oeis.a397;

import irvine.oeis.base.DigitMultisetSelector;

/**
 * A397643 Numbers with digits in nondecreasing order having only digits 1 through 3.
 * @author Gregory Morse
 */
public class A397643 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A397643() {
    super(1, false, false, "123", (digits, sum, product) -> true);
  }
}
