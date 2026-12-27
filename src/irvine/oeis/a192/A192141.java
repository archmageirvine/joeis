package irvine.oeis.a192;

import irvine.oeis.transform.DecimalDivisorFunctions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192141 Palindromic concatenation of prime divisors of numbers from A192140.
 * @author Gregory Morse
 */
public class A192141 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192141() {
    super(1, new A192140(), DecimalDivisorFunctions::primeWord);
  }
}
