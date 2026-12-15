package irvine.oeis.a276;

import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276933
 * @author Gregory Morse
 */
public class A276933 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276933() {
    super(0, new A276932(), FactorialBaseDigits::shiftLeft);
  }
}
