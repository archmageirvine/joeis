package irvine.oeis.a208;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A208576 Multiplicative persistence of n in factorial base.
 * @author Gregory Morse
 */
public class A208576 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A208576() {
    super(0, new A001477(), FactorialBaseDigits::persistence);
  }
}
