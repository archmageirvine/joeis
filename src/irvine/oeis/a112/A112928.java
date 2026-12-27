package irvine.oeis.a112;

import irvine.oeis.FilterSequence;

/**
 * A112928 Primes in sequence A112926.
 * @author Gregory Morse
 */
public class A112928 extends FilterSequence {

  /** Construct the sequence. */
  public A112928() {
    super(1, new A112926(), t -> t.isProbablePrime());
  }
}
