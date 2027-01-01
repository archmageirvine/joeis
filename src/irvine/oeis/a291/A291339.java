package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A291339 Primes p such that p^3*q^3 + p^3 + q^3 is prime, where q is the next prime after p.
 * @author Gregory Morse
 */
public class A291339 extends PrimeFilterSequence {

  protected A291339(final int power) {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      return p.multiply(q).pow(3).add(p.pow(power)).add(q.pow(power)).isProbablePrime();
    });
  }

  /** Construct the sequence. */
  public A291339() {
    this(3);
  }
}
