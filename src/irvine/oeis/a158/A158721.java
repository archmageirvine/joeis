package irvine.oeis.a158;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A158721 Primes p such that (p + 1)/3 + p is prime.
 * @author Gregory Morse
 */
public class A158721 extends FilterSequence {

  /** Construct the sequence. */
  public A158721() {
    super(1, new A000040(), p -> p.mod(3) == 2 && p.add(1).divide(3).add(p).isProbablePrime());
  }
}
