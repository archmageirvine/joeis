package irvine.oeis.a002;

import irvine.oeis.FilterSequence;

/**
 * A002273 Theta series of 28-dimensional Quebbemann lattice.
 * @author Gregory Morse
 */
public class A002273 extends FilterSequence {

  /** Construct the sequence. */
  public A002273() {
    super(0, new A002520(), (n, k) -> (n & 1) == 0);
  }
}
