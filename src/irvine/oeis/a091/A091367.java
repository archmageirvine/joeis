package irvine.oeis.a091;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A091367 Primes p such that the sum of the digits raised to the 4th power is prime.
 * @author Gregory Morse
 */
public class A091367 extends PrimeFilterSequence {

  /** Test whether the sum of the given powers of the digits is prime. */
  public static boolean isPrimeSum(final Z p, final int power) {
    long sum = 0;
    final String s = p.toString();
    for (int j = 0; j < s.length(); ++j) {
      final int d = s.charAt(j) - '0';
      long v = 1;
      for (int i = 0; i < power; ++i) {
        v *= d;
      }
      sum += v;
    }
    return Predicates.PRIME.is(sum);
  }

  /** Construct the sequence. */
  public A091367() {
    super(1, p -> isPrimeSum(p, 4));
  }
}
