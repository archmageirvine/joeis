package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223305
 * @author Gregory Morse
 */
public class A223305 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223305() {
    super(triangle(4, true), -1);
  }
}
