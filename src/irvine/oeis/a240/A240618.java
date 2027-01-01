package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A240618 Primes p such that p*q*r + 2 is prime, where q and r are the next two primes after p.
 * @author Gregory Morse
 */
public class A240618 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A240618() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      final Z t = p.multiply(q).multiply(Functions.NEXT_PRIME.z(q));
      return t.add(2).isProbablePrime();
    });
  }
}
