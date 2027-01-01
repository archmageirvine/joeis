package irvine.oeis.a270;

import irvine.oeis.FilterSequence;
import irvine.oeis.a242.A242979;

/**
 * A270972 Primes p such that p-2, p^2-2 and p^3-2 are all prime.
 * @author Gregory Morse
 */
public class A270972 extends FilterSequence {

  /** Construct the sequence. */
  public A270972() {
    super(1, new A242979(), p -> p.subtract(2).isProbablePrime());
  }
}
