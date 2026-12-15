package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223464
 * @author Gregory Morse
 */
public class A223464 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223464() {
    super(triangle(6, false), 5);
  }
}
