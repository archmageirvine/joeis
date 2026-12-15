package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223465
 * @author Gregory Morse
 */
public class A223465 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223465() {
    super(triangle(6, false), 6);
  }
}
