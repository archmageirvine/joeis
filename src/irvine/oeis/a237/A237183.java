package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A237183 Primes p with phi(p+1) - 1 and phi(p+1) + 1 both prime, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A237183 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A237183() {
    super(1, p -> {
      final Z t = Functions.PHI.z(p.add(1));
      return t.subtract(1).isProbablePrime() && t.add(1).isProbablePrime();
    });
  }
}
