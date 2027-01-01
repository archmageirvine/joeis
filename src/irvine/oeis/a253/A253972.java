package irvine.oeis.a253;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A253972 Primes p such that p + nextprime(p) is divisible by 8.
 * @author Gregory Morse
 */
public class A253972 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A253972() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      return p.add(q).mod(8) == 0;
    });
  }
}
