package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223432
 * @author Gregory Morse
 */
public class A223432 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223432() {
    super(triangle(5, false), -1);
  }
}
