package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223431
 * @author Gregory Morse
 */
public class A223431 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223431() {
    super(triangle(5, false), 7);
  }
}
