package irvine.oeis.a197;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002473;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A197181 Numbers that are a divisor of the product of the factorials of their digits in decimal representation.
 * @author Gregory Morse
 */
public class A197181 extends FilterSequence {

  /** Construct the sequence. */
  public A197181() {
    super(1, new A002473(), DecimalDivisorFunctions::factorialDivides);
  }
}
