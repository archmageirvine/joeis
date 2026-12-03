package irvine.oeis.a153;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A153880 Shift factorial base representation left by one digit.
 * @author Gregory Morse
 */
public class A153880 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A153880() {
    super(0, new A001477(), n -> FactorialBaseDigits.shiftLeft(n));
  }
}
