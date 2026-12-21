package irvine.oeis.a110;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A110581 Primes p such that 2p-1 is prime, but 4p-3 is not prime.
 * @author Gregory Morse
 */
public class A110581 extends FilterSequence {

  /** Construct the sequence. */
  public A110581() {
    super(1, new A000040().skip(1), n ->
      n.multiply(2).subtract(1).isProbablePrime() && (!n.multiply(4).subtract(3).isProbablePrime()));
  }
}
