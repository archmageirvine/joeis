package irvine.oeis.a323;

import irvine.oeis.FilterSequence;

/**
 * A323067 Primes whose binary complement (A035327) is a square.
 * @author Gregory Morse
 */
public class A323067 extends FilterSequence {

  /** Construct the sequence. */
  public A323067() {
    super(1, new A323066(), PRIME);
  }
}
