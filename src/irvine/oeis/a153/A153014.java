package irvine.oeis.a153;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A153014 Primes p such that p^2-2 and p^2-2p+2 are also prime.
 * @author Gregory Morse
 */
public class A153014 extends FilterSequence {

  /** Construct the sequence. */
  public A153014() {
    super(1, new A000040(), n ->
      n.pow(2).subtract(2).isProbablePrime() && n.pow(2).subtract(n.multiply(2)).add(2).isProbablePrime());
  }
}
