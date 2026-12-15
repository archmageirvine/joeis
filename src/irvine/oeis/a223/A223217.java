package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223217
 * @author Gregory Morse
 */
public class A223217 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223217() {
    super(triangle(3, true), 7);
  }
}
