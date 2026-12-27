package irvine.oeis.a132;

import irvine.oeis.FilterSequence;
import irvine.oeis.a007.A007510;

/**
 * A132254 Isolated primes congruent to {11, 13} mod 30.
 * @author Gregory Morse
 */
public class A132254 extends FilterSequence {

  /** Construct the sequence. */
  public A132254() {
    super(1, new A007510(), p -> {
      final long r = p.mod(30);
      return r == 11 || r == 13;
    });
  }
}
