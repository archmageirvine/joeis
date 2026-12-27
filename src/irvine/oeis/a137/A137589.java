package irvine.oeis.a137;

import irvine.oeis.a000.A000040;
import irvine.oeis.base.DigitEdits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A137589 a(n) is the integer that results after deletion of all digits of n-th prime, except the initial digit and the final digit.
 * @author Gregory Morse
 */
public class A137589 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A137589() {
    super(1, new A000040(), DigitEdits::endDigits);
  }
}
