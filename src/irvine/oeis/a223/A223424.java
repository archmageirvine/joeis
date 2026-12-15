package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223424
 * @author Gregory Morse
 */
public class A223424 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223424() {
    super(triangle(5, false), 0);
  }
}
