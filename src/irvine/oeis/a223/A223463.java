package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223463
 * @author Gregory Morse
 */
public class A223463 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223463() {
    super(triangle(6, false), 4);
  }
}
