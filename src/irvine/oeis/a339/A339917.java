package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A339917 Primes p such that p+k and p^2+k are prime, where k = (p^2-1)/6.
 * @author Gregory Morse
 */
public class A339917 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A339917() {
    super(1, p -> {
      final Z delta = p.square().subtract(1).divide(6);
      return p.compareTo(Z.THREE) > 0 && p.add(delta).isProbablePrime() && p.square().add(delta).isProbablePrime();
    });
  }
}
