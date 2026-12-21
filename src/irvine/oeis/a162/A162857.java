package irvine.oeis.a162;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A162857 Primes of the form 4p - 1, p a prime.
 * @author Gregory Morse
 */
public class A162857 extends FilterSequence {

  /** Construct the sequence. */
  public A162857() {
    super(1, new A000040(), p -> p.mod(4) == 3 && p.add(1).divide(4).isProbablePrime());
  }
}
