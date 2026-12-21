package irvine.oeis.a107;

import irvine.oeis.triangle.Inverse;

/**
 * A107728 Matrix inverse of A107722.
 * @author Gregory Morse
 */
public class A107728 extends Inverse {

  /** Construct the sequence. */
  public A107728() {
    super(0, new A107722());
  }
}
