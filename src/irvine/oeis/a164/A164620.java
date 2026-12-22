package irvine.oeis.a164;

import irvine.math.q.Q;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A164620 Primes p such that 1 +p*floor(p/2) is also prime.
 * @author Gregory Morse
 */
public class A164620 extends FilterSequence {

  /** Construct the sequence. */
  public A164620() {
    super(1, new A000040(), n -> n.multiply(new Q(n, 2).floor()).add(1).isProbablePrime());
  }
}
