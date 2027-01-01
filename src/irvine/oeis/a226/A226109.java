package irvine.oeis.a226;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A226109 Triangular numbers t such that t - 4, t - 2, t + 2, t + 4 are four primes.
 * @author Gregory Morse
 */
public class A226109 extends FilterSequence {

  /** Construct the sequence. */
  public A226109() {
    super(1, new A000217(), n -> n.subtract(4).isProbablePrime() && n.subtract(2).isProbablePrime()
      && n.add(2).isProbablePrime() && n.add(4).isProbablePrime());
  }
}
