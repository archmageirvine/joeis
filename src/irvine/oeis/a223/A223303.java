package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223303
 * @author Gregory Morse
 */
public class A223303 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223303() {
    super(triangle(4, true), 6);
  }
}
