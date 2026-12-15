package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223216
 * @author Gregory Morse
 */
public class A223216 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223216() {
    super(triangle(3, true), 6);
  }
}
