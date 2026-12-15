package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223345
 * @author Gregory Morse
 */
public class A223345 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223345() {
    super(triangle(3, false), 0);
  }
}
