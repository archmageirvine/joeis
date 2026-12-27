package irvine.oeis.a128;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A128925 Primes p such that at least one of the two numbers p^2 - 6, p^2 + 6 is prime.
 * @author Gregory Morse
 */
public class A128925 extends FilterSequence {

  /** Construct the sequence. */
  public A128925() {
    super(1, new A000040().skip(1), n -> n.square().subtract(6).isProbablePrime() || n.square().add(6).isProbablePrime());
  }
}
