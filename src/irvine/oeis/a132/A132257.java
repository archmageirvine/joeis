package irvine.oeis.a132;

import irvine.oeis.FilterSequence;
import irvine.oeis.a007.A007510;

/**
 * A132257 Isolated primes congruent to {11, 13, 17, 19} mod 30.
 * @author Gregory Morse
 */
public class A132257 extends FilterSequence {

  /** Construct the sequence. */
  public A132257() {
    super(1, new A007510(), p -> {
      final long r = p.mod(30);
      return r == 11 || r == 13 || r == 17 || r == 19;
    });
  }
}
