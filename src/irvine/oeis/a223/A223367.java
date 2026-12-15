package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223367
 * @author Gregory Morse
 */
public class A223367 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223367() {
    super(triangle(6, true), 5);
  }
}
