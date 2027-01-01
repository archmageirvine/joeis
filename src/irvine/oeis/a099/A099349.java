package irvine.oeis.a099;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A099349 Primes p such that p + nextprime(p) is the arithmetic mean of a pair of twin primes.
 * @author Gregory Morse
 */
public class A099349 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A099349() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      final Z sum = p.add(q);
      return sum.subtract(1).isProbablePrime() && sum.add(1).isProbablePrime();
    });
  }
}
