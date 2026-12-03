package irvine.oeis.a339;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A339012 Written in factorial base, n ends in a(n) consecutive non-0 digits.
 * @author Gregory Morse
 */
public class A339012 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A339012() {
    super(0, new A001477(), n -> FactorialBaseDigits.trailingNonzero(n));
  }
}
