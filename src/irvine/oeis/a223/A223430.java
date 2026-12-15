package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223430
 * @author Gregory Morse
 */
public class A223430 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223430() {
    super(triangle(5, false), 6);
  }
}
