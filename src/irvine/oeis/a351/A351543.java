package irvine.oeis.a351;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005843;

/**
 * A351543 Even numbers k such that there is an odd prime p that divides sigma(k), but valuation(k, p) differs from valuation(sigma(k), p), and p does not divide A003961(k), where A003961 is fully multiplicative with a(p) = nextprime(p), and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A351543 extends FilterSequence {

  /** Construct the sequence. */
  public A351543() {
    super(1, new A005843().skip(), n -> A351555.violations(n) > 0);
  }
}
