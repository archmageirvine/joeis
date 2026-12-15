package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223344
 * @author Gregory Morse
 */
public class A223344 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223344() {
    super(triangle(5, true), -1);
  }
}
