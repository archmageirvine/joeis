package irvine.oeis.a377;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A377886 Prime-based Brazilian numbers: numbers k such that there is a prime number p with 1 &lt; p &lt; k-1 such that the representation of k in base p has all equal digits.
 * @author Gregory Morse
 */
public class A377886 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A377886() {
    super(1, n -> {
      for (long k = 2; k <= n / k; ++k) {
        if (n % k == 0 && n / k > k + 1 && Predicates.PRIME.is(n / k - 1)) {
          return true;
        }
        if (n % k != 0 && Predicates.REPDIGIT.is(k, n) && Predicates.PRIME.is(k)) {
          return true;
        }
      }
      return false;
    });
  }
}
