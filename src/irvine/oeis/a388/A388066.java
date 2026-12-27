package irvine.oeis.a388;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a007.A007504;

/**
 * A388066 Numbers k such that the sum of the first k primes minus one is prime.
 * @author Gregory Morse
 */
public class A388066 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A388066() {
    super(1, 1, new A007504().skip(1), t -> t.subtract(1).isProbablePrime());
  }
}
