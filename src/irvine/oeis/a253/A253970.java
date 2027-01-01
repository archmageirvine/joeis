package irvine.oeis.a253;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A253970 Primes p such that p + nextprime(p) is divisible by 5.
 * @author Gregory Morse
 */
public class A253970 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A253970() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      return p.add(q).mod(5) == 0;
    });
  }
}
