package irvine.oeis.prime;

import java.util.function.Predicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Screen out small prime factors before testing large candidates for probable primality.
 * @author Gregory Morse
 */
public class LargePrimePredicate implements Predicate<Z> {

  private static final int LIMIT = 10000;
  private static final Z SMALL_PRIMES = Functions.PRIMORIAL.z(LIMIT);

  @Override
  public boolean test(final Z n) {
    return n.compareTo(LIMIT) <= 0 ? n.isProbablePrime() : SMALL_PRIMES.gcd(n).isOne() && n.bigIntegerValue().isProbablePrime(100);
  }
}
