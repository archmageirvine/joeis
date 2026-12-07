package irvine.oeis.a351;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A351576 Factorial base expansion of n reinterpreted as a primorial base expansion, then converted back to decimal.
 * decimal.
 * @author Gregory Morse
 */
public class A351576 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A351576() {
    super(0, new A001477(), FactorialBaseDigits::reinterpretPrimorial);
  }
}
