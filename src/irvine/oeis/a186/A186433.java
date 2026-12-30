package irvine.oeis.a186;

import irvine.oeis.triangle.Inverse;

/**
 * A186433 Matrix inverse of A186432.
 * @author Gregory Morse
 */
public class A186433 extends Inverse {

  /** Construct the sequence. */
  public A186433() {
    super(0, new A186432());
  }
}
