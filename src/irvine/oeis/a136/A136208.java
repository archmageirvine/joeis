package irvine.oeis.a136;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A136208 Primes p such that p-8 or p+8 is prime.
 * @author Gregory Morse
 */
public class A136208 extends FilterSequence {

  /** Construct the sequence. */
  public A136208() {
    super(1, new A000040(), n -> n.subtract(8).isProbablePrime() || n.add(8).isProbablePrime());
  }
}
