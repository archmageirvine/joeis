package irvine.oeis.a344;

import irvine.oeis.FilterSequence;

/**
 * A344694 Numbers k, not powers of primes, for which A011772(k) divides A344875(k), and for all proper divisors d of k, A011772(d) &lt; A011772(k).
 * @author Gregory Morse
 */
public class A344694 extends FilterSequence {

  /** Construct the sequence. */
  public A344694() {
    super(1, new A344975(), k -> A344758.leastDivisor(k).equals(k));
  }
}
