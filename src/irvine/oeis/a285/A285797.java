package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A285797 Number of ways to write n as an ordered sum of two numbers that are the product of an odd number of distinct primes.
 * @author Gregory Morse
 */
public class A285797 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A285797() {
    super(0, k -> k > 0 && Functions.MOBIUS.i(k) == -1,
      m -> m > 0 && Functions.MOBIUS.i(m) == -1);
  }
}
