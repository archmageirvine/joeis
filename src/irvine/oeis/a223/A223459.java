package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223459
 * @author Gregory Morse
 */
public class A223459 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223459() {
    super(triangle(6, false), 0);
  }
}
