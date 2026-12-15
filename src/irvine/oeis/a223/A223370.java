package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223370
 * @author Gregory Morse
 */
public class A223370 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223370() {
    super(triangle(6, true), -1);
  }
}
