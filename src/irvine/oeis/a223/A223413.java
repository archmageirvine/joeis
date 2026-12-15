package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223413
 * @author Gregory Morse
 */
public class A223413 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223413() {
    super(triangle(4, false), 6);
  }
}
