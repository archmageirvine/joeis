package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223304
 * @author Gregory Morse
 */
public class A223304 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223304() {
    super(triangle(4, true), 7);
  }
}
