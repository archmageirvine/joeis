package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223414
 * @author Gregory Morse
 */
public class A223414 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223414() {
    super(triangle(4, false), 7);
  }
}
