package irvine.oeis.a182;

import irvine.oeis.FilterSequence;

/**
 * A182092 Primes in A182040.
 * @author Gregory Morse
 */
public class A182092 extends FilterSequence {

  /** Construct the sequence. */
  public A182092() {
    super(1, new A182040(), t -> t.isProbablePrime());
  }
}
