package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223366
 * @author Gregory Morse
 */
public class A223366 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223366() {
    super(triangle(6, true), 4);
  }
}
