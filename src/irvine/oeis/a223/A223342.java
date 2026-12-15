package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223342
 * @author Gregory Morse
 */
public class A223342 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223342() {
    super(triangle(5, true), 6);
  }
}
