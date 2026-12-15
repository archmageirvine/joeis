package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223218
 * @author Gregory Morse
 */
public class A223218 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223218() {
    super(triangle(3, true), -1);
  }
}
