package irvine.oeis.a132;

import irvine.oeis.FilterSequence;
import irvine.oeis.a007.A007510;

/**
 * A132248 Isolated primes congruent to 1 (mod 30).
 * @author Gregory Morse
 */
public class A132248 extends FilterSequence {

  /** Construct the sequence. */
  public A132248() {
    super(1, new A007510(), p -> p.mod(30) == 1);
  }
}
