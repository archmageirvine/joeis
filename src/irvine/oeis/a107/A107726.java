package irvine.oeis.a107;

import irvine.oeis.triangle.Inverse;

/**
 * A107726 Matrix inverse of triangle A107717, read by rows.
 * @author Gregory Morse
 */
public class A107726 extends Inverse {

  /** Construct the sequence. */
  public A107726() {
    super(0, new A107717());
  }
}
