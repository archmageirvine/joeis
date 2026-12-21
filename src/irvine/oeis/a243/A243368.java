package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A243368 Primes p such that q = p^2 + 10 and q^2 + 10 are also prime.
 * @author Gregory Morse
 */
public class A243368 extends FilterSequence {

  /** Construct the sequence. */
  public A243368() {
    super(1, new A000040(), p -> {
      final Z q = p.square().add(10);
      return q.isProbablePrime() && q.square().add(10).isProbablePrime();
    });
  }
}
