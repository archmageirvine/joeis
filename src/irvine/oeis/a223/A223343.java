package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223343
 * @author Gregory Morse
 */
public class A223343 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223343() {
    super(triangle(5, true), 7);
  }
}
