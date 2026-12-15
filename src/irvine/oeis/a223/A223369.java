package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223369
 * @author Gregory Morse
 */
public class A223369 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223369() {
    super(triangle(6, true), 7);
  }
}
