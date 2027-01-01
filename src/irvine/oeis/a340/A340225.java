package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A340225 Primes p such that 2*p+q and 2*p+r are prime, where q and r are the next two primes after p.
 * @author Gregory Morse
 */
public class A340225 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A340225() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      return p.multiply2().add(q).isProbablePrime() && p.multiply2().add(Functions.NEXT_PRIME.z(q)).isProbablePrime();
    });
  }
}
