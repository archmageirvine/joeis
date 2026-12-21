package irvine.oeis.a224;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A224990 Primes p such that q = 2*p^2 - 1 and 2*p*q - 1 are also prime.
 * @author Gregory Morse
 */
public class A224990 extends FilterSequence {

  /** Construct the sequence. */
  public A224990() {
    super(1, new A000040(), p -> {
      final Z q = p.square().multiply2().subtract(1);
      return q.isProbablePrime() && p.multiply(q).multiply2().subtract(1).isProbablePrime();
    });
  }
}
