package irvine.oeis.a253;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A253969 Primes p such that p + nextprime(p) is divisible by 6.
 * @author Gregory Morse
 */
public class A253969 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A253969() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      return p.add(q).mod(6) == 0;
    });
  }
}
