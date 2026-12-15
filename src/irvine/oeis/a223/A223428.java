package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223428
 * @author Gregory Morse
 */
public class A223428 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223428() {
    super(triangle(5, false), 4);
  }
}
