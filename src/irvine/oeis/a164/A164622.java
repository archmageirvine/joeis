package irvine.oeis.a164;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A164622 Primes p such that p*floor(p/2) - 4 and p*floor(p/2) + 4 are prime numbers.
 * @author Gregory Morse
 */
public class A164622 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A164622() {
    super(1, p -> {
      final Z t = p.multiply(p.divide2());
      return t.subtract(4).isProbablePrime() && t.add(4).isProbablePrime();
    });
  }
}
