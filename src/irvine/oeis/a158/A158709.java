package irvine.oeis.a158;

import irvine.math.q.Q;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A158709 Primes p such that p + ceiling(p/2) is prime.
 * @author Gregory Morse
 */
public class A158709 extends FilterSequence {

  /** Construct the sequence. */
  public A158709() {
    super(1, new A000040(), n -> new Q(n.multiply(3), 2).ceiling().isProbablePrime());
  }
}
