package irvine.oeis.a164;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A164621 Primes p such that p*floor(p/2)-2 and p*floor(p/2)+2 are also prime numbers.
 * @author Gregory Morse
 */
public class A164621 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A164621() {
    super(1, p -> {
      final Z t = p.multiply(p.divide2());
      return t.subtract(2).isProbablePrime() && t.add(2).isProbablePrime();
    });
  }
}
