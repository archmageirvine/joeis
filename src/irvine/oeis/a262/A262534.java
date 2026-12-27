package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a000.A000215;

/**
 * A262534 Numbers k such that phi(k-2) = phi(k-1) = (k-1) / 2.
 * @author Georg Fischer, Gregory Morse
 */
public class A262534 extends FiniteSequence {

  /** Construct the sequence. */
  public A262534() {
    super(1, FINITE, new Z[0]);
    // If phi(k-1) = (k-1)/2, k-1 = 2^m. Then phi(k-2) is a power of 2,
    // so 2^m-1 is a product of distinct Fermat primes. Expanding in binary
    // gives a 1 at each subset sum of their exponents, with no carries.
    // These must fill [0,m), so the primes form an initial segment.
    final A000215 fermat = new A000215();
    Z k;
    do {
      k = fermat.next();
      add(k);
    } while (k.isPrime());
  }
}
