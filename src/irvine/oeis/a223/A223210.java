package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223210
 * @author Gregory Morse
 */
public class A223210 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223210() {
    super(triangle(3, true), 0);
  }
}
