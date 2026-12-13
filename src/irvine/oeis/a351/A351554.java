package irvine.oeis.a351;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A351554 Numbers k such that there are no odd prime factors p of sigma(k) such that p does not divide A003961(k) and the valuation(k, p) is different from valuation(sigma(k), p), where A003961 is fully multiplicative with a(p) = nextprime(p), and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A351554 extends FilterSequence {

  /** Construct the sequence. */
  public A351554() {
    super(1, new A000027(), n -> A351555.violations(n) == 0);
  }
}
