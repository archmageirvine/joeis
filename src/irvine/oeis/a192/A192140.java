package irvine.oeis.a192;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A192140 Palindromic numbers m such that their concatenation of prime divisors are also palindromic numbers.
 * @author Gregory Morse
 */
public class A192140 extends FilterSequence {

  /** Construct the sequence. */
  public A192140() {
    super(1, new A002113().skip(1), n -> !n.isOne() && DecimalDivisorFunctions.palindrome(DecimalDivisorFunctions.primeWord(n)));
  }
}
