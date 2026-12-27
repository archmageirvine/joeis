package irvine.oeis.a121;

import irvine.factor.prime.Fast;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001228;

/**
 * A121236 Primes of the form A001228(n) + 1 and A001228(n) - 1 where A001228 = orders of sporadic simple groups.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A121236 extends FiniteSequence {

  private static boolean isPrime(final Z n) {
    // All candidates exceed 37. By Sorenson and Webster, the first
    // twelve prime bases suffice below the indicated bound.
    final Fast prime = new Fast();
    for (long p = 2; p <= 37; p = prime.nextPrime(p)) {
      if (!Predicates.STRONG_PSEUDOPRIME.is(p, n)) {
        return false;
      }
    }
    if (n.compareTo(new Z("318665857834031151167461")) >= 0) {
      throw new ArithmeticException();
    }
    return true;
  }

  /** Construct the sequence. */
  public A121236() {
    super(1, FINITE, new int[0]);
    final A001228 orders = new A001228();
    Z order;
    while ((order = orders.next()) != null) {
      final Z lower = order.subtract(1);
      if (isPrime(lower)) {
        add(lower);
      }
      final Z upper = order.add(1);
      if (isPrime(upper)) {
        add(upper);
      }
    }
  }
}
