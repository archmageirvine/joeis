package irvine.oeis.a132;

import irvine.oeis.FilterSequence;
import irvine.oeis.a007.A007510;

/**
 * A132259 Isolated primes congruent to {1, 17, 19, 29} mod 30.
 * @author Gregory Morse
 */
public class A132259 extends FilterSequence {

  /** Construct the sequence. */
  public A132259() {
    super(1, new A007510(), p -> {
      final long r = p.mod(30);
      return r == 1 || r == 17 || r == 19 || r == 29;
    });
  }
}
