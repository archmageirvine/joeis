package irvine.oeis.a237;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A237890 Primes p such that p^2 + 4 and p^2 + 10 are also primes.
 * @author Gregory Morse
 */
public class A237890 extends FilterSequence {

  /** Construct the sequence. */
  public A237890() {
    super(1, new A000040(), n -> n.pow(2).add(4).isProbablePrime() && n.pow(2).add(10).isProbablePrime());
  }
}
