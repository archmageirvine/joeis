package irvine.oeis.a351;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005843;

/**
 * A351553 Even numbers k such that there are no odd prime factors p of sigma(k) such that p does not divide A003961(k) and the valuation(k, p) is different from valuation(sigma(k), p), where A003961 is fully multiplicative with a(p) = nextprime(p), and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A351553 extends FilterSequence {

  /** Construct the sequence. */
  public A351553() {
    super(1, new A005843().skip(), n -> A351555.violations(n) == 0);
  }
}
