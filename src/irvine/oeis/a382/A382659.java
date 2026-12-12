package irvine.oeis.a382;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A382659 Numbers k such that k &lt; A053669(k)^2 * A380539(k), i.e., k &lt; A382248(k).
 * @author Gregory Morse
 */
public class A382659 extends Sequence1 {
  private final Iterator<Z> mValues;

  /** Construct the sequence. */
  public A382659() {
    this(false);
  }

  /**
   * Construct the integers below the product bound from their first two missing primes.
   * @param squareSecond whether the second missing prime is also squared
   */
  protected A382659(final boolean squareSecond) {
    final Fast primes = new Fast();
    final List<Z> smaller = new ArrayList<>();
    final Set<Z> answers = new TreeSet<>();
    Z primorial = Z.ONE;
    final int exponent = squareSecond ? 2 : 1;
    for (long j = 2; ; j = primes.nextPrime(j)) {
      final Z q = Z.valueOf(j);
      // If P(q) >= q^5, every admissible k is at least P(q)/p > p^2 q^2.
      // For q >= 32 the inequality persists at the next prime r: by
      // Bertrand, P(r) = q P(q) >= q^6 >= (2q)^5 > r^5.
      if (j >= 32 && primorial.compareTo(q.pow(5)) >= 0) {
        break;
      }
      for (final Z p : smaller) {
        final Z base = primorial.divide(p);
        final Z bound = p.square().multiply(q.pow(exponent));
        for (Z k = base; k.compareTo(bound) < 0; k = k.add(base)) {
          if (!k.mod(p).isZero() && !k.mod(q).isZero()) {
            answers.add(k);
          }
        }
      }
      smaller.add(q);
      primorial = primorial.multiply(q);
    }
    mValues = answers.iterator();
  }

  @Override
  public Z next() {
    return mValues.hasNext() ? mValues.next() : null;
  }
}
