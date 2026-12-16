package irvine.oeis.a276;

import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276933 Row 3 of A276953: a(n) = A153880(A153880(A273670(n))).
 * @author Gregory Morse
 */
public class A276933 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276933() {
    super(0, new A276932(), FactorialBaseDigits::shiftLeft);
  }
}
