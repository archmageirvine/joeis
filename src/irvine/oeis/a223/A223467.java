package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223467
 * @author Gregory Morse
 */
public class A223467 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223467() {
    super(triangle(6, false), -1);
  }
}
