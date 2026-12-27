package irvine.oeis.a192;

import irvine.oeis.transform.DecimalDivisorFunctions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192138 Palindromic concatenation of prime divisors of numbers from A192137.
 * @author Gregory Morse
 */
public class A192138 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192138() {
    super(1, new A192137(), DecimalDivisorFunctions::primeWord);
  }
}
