package irvine.oeis.a111;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A111252 Primes p such that the difference between the closest squares surrounding p is prime.
 * @author Gregory Morse
 */
public class A111252 extends FilterSequence {

  /** Construct the sequence. */
  public A111252() {
    super(1, new A000040(), n -> n.sqrt().multiply(2).add(1).abs().isProbablePrime());
  }
}
