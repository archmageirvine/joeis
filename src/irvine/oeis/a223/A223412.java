package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223412
 * @author Gregory Morse
 */
public class A223412 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223412() {
    super(triangle(4, false), 5);
  }
}
