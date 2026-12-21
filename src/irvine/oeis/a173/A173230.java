package irvine.oeis.a173;

import irvine.math.q.Q;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A173230 Primes p of the form 6k+1 such that 6p+1 is also prime.
 * @author Gregory Morse
 */
public class A173230 extends FilterSequence {

  /** Construct the sequence. */
  public A173230() {
    super(1, new A000040(), n -> new Q(n.subtract(1), 6).isInteger() && n.multiply(6).add(1).isProbablePrime());
  }
}
