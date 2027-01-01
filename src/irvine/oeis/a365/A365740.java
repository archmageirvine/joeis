package irvine.oeis.a365;

import irvine.math.predicate.Predicates;

/**
 * A365740 Length of the longest subsequence of {m: 1&lt;=m&lt;=n, m not prime} on which the Euler totient function phi A000010 is nondecreasing.
 * @author Gregory Morse
 */
public class A365740 extends A365339 {

  @Override
  protected boolean include(final long n) {
    return !Predicates.PRIME.is(n);
  }
}
