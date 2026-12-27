package irvine.oeis.a193;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A193051 Primes p such that 12*p^2-1 and 16*p^3-1 are also primes.
 * @author Gregory Morse
 */
public class A193051 extends FilterSequence {

  /** Construct the sequence. */
  public A193051() {
    super(1, new A000040(), n ->
      n.square().multiply(12).subtract(1).isProbablePrime() && n.pow(3).multiply(16)
        .subtract(1).isProbablePrime());
  }
}
