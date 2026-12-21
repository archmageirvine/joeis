package irvine.oeis.a141;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A141438 Primes p such that p+4 is prime and (p+5)/6 is composite.
 * @author Gregory Morse
 */
public class A141438 extends FilterSequence {

  /** Construct the sequence. */
  public A141438() {
    super(1, new A000040(), p -> p.mod(6) == 1 && p.add(4).isProbablePrime() && !p.add(5).divide(6).isProbablePrime());
  }
}
