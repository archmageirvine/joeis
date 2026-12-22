package irvine.oeis.a258;

import irvine.math.q.Q;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A258032 Primes p such that p^3 with the rightmost digit removed is also prime.
 * @author Gregory Morse
 */
public class A258032 extends FilterSequence {

  /** Construct the sequence. */
  public A258032() {
    super(1, new A000040(), n -> new Q(n.pow(3), 10).floor().isProbablePrime());
  }
}
