package irvine.oeis.a164;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A164624 Primes p such that p + Floor[p/2] + Floor[p/3] is prime.
 * @author Gregory Morse
 */
public class A164624 extends FilterSequence {

  /** Construct the sequence. */
  public A164624() {
    super(1, new A000040(), p -> p.add(p.divide2()).add(p.divide(3)).isProbablePrime());
  }
}
