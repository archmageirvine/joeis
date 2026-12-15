package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223298
 * @author Gregory Morse
 */
public class A223298 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223298() {
    super(triangle(4, true), 0);
  }
}
