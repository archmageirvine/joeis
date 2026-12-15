package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223341
 * @author Gregory Morse
 */
public class A223341 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223341() {
    super(triangle(5, true), 5);
  }
}
