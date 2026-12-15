package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223407
 * @author Gregory Morse
 */
public class A223407 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223407() {
    super(triangle(4, false), 0);
  }
}
