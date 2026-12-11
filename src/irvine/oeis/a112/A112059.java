package irvine.oeis.a112;

import irvine.oeis.FilterSequence;

/**
 * A112059 Nonzero terms of A112053 and A112080.
 * @author Gregory Morse
 */
public class A112059 extends FilterSequence {

  /** Construct the sequence. */
  public A112059() {
    super(1, new A112053(), NONZERO);
  }
}
