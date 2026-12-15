package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223340
 * @author Gregory Morse
 */
public class A223340 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223340() {
    super(triangle(5, true), 4);
  }
}
