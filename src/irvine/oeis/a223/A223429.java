package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223429
 * @author Gregory Morse
 */
public class A223429 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223429() {
    super(triangle(5, false), 5);
  }
}
