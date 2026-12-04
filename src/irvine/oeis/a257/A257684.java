package irvine.oeis.a257;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A257684 Discard the rightmost digit from the factorial base representation of n and subtract one from all remaining nonzero digits, then convert back to decimal.
 * remaining nonzero digits, then convert back to decimal.
 * @author Gregory Morse
 */
public class A257684 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A257684() {
    super(0, new A001477(), n -> FactorialBaseDigits.shiftRight(n, (d, p) -> d.isZero() ? d : d.subtract(1)));
  }
}
