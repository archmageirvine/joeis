package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223352
 * @author Gregory Morse
 */
public class A223352 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223352() {
    super(triangle(3, false), -1);
  }
}
