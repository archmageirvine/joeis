package irvine.oeis.a158;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A158720 Primes p such that Floor[p/3]+p is prime.
 * @author Gregory Morse
 */
public class A158720 extends FilterSequence {

  /** Construct the sequence. */
  public A158720() {
    super(1, new A000040(), p -> p.add(p.divide(3)).isProbablePrime());
  }
}
