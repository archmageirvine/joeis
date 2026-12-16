package irvine.oeis.a276;

import irvine.oeis.a273.A273670;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276932 Row 2 of A276953: a(n) = A153880(A273670(n)).
 * @author Gregory Morse
 */
public class A276932 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276932() {
    super(0, new A273670(), FactorialBaseDigits::shiftLeft);
  }
}
