package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223415
 * @author Gregory Morse
 */
public class A223415 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223415() {
    super(triangle(4, false), -1);
  }
}
