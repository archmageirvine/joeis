package irvine.oeis.a378;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a005.A005153;
import irvine.oeis.a267.A267124;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A378202 Largest primitive practical number that divides the n-th practical number - A005153(n).
 * @author Gregory Morse
 */
public class A378202 extends SimpleTransformSequence {

  /**
   * Largest primitive practical divisor of a practical number.
   * @param n practical number
   * @param samePrimes require the same prime divisors as n
   * @return largest eligible divisor
   */
  public static Z largestPrimitiveDivisor(final Z n, final boolean samePrimes) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    final Z[] primes = samePrimes ? Jaguar.factor(n).toZArray() : null;
    for (int k = d.length - 1; k > 0; --k) {
      final Z v = d[k];
      if (primes != null) {
        boolean ok = true;
        for (final Z q : primes) {
          if (!v.mod(q).isZero()) {
            ok = false;
            break;
          }
        }
        if (!ok) {
          continue;
        }
      }
      if (Predicates.PRACTICAL.is(v) && A267124.isPrimitivePractical(v)) {
        return v;
      }
    }
    return Z.ONE;
  }

  /** Construct the sequence. */
  public A378202() {
    super(1, new A005153(), k -> largestPrimitiveDivisor(k, false));
  }
}
