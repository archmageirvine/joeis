package irvine.oeis.a132;

import irvine.oeis.FilterSequence;
import irvine.oeis.a007.A007510;

/**
 * A132252 Isolated primes congruent to 19 (mod 30).
 * @author Gregory Morse
 */
public class A132252 extends FilterSequence {

  /** Construct the sequence. */
  public A132252() {
    super(1, new A007510(), p -> p.mod(30) == 19);
  }
}
