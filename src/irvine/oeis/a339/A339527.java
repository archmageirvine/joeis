package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A339527 Primes p for which p + k and p^2 + k are prime, where k = (p^2-1)/12.
 * @author Gregory Morse
 */
public class A339527 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A339527() {
    super(1, p -> {
      final Z delta = p.square().subtract(1).divide(12);
      return p.compareTo(Z.THREE) > 0 && p.add(delta).isProbablePrime() && p.square().add(delta).isProbablePrime();
    });
  }
}
