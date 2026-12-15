package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223302
 * @author Gregory Morse
 */
public class A223302 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223302() {
    super(triangle(4, true), 5);
  }
}
