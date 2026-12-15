package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223368
 * @author Gregory Morse
 */
public class A223368 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223368() {
    super(triangle(6, true), 6);
  }
}
