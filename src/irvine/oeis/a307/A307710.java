package irvine.oeis.a307;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A307710 a(n) is the determinant of the Vandermonde matrix of the digits of n in factorial base.
 * @author Gregory Morse
 */
public class A307710 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A307710() {
    super(0, new A001477(), FactorialBaseDigits::vandermonde);
  }
}
