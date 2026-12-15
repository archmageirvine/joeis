package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223466
 * @author Gregory Morse
 */
public class A223466 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223466() {
    super(triangle(6, false), 7);
  }
}
