package irvine.oeis.a107;

import irvine.oeis.triangle.Inverse;

/**
 * A107727 Matrix inverse of A107719.
 * @author Gregory Morse
 */
public class A107727 extends Inverse {

  /** Construct the sequence. */
  public A107727() {
    super(0, new A107719());
  }
}
