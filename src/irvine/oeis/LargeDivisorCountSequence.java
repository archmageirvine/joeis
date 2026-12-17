package irvine.oeis;

import java.util.function.BiPredicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Finite searches whose solutions satisfy n &lt;= 2*tau(n)^2.
 * @author Gregory Morse
 */
public class LargeDivisorCountSequence extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param predicate test on n and its divisor count
   */
  protected LargeDivisorCountSequence(final BiPredicate<Integer, Integer> predicate) {
    super(1, FINITE, new Z[0]);
    // The local maxima of (e+1)^3/p^e for p=2,3,5,7 are 8,3,8/5,8/7;
    // for larger primes the maximum is 1. Thus tau^3 < 44n and tau < 88.
    for (int k = 1; k < 2 * 88 * 88; ++k) {
      final int tau = Functions.SIGMA0.i(k);
      if (k <= 2 * tau * tau && predicate.test(k, tau)) {
        add(Z.valueOf(k));
      }
    }
  }
}
