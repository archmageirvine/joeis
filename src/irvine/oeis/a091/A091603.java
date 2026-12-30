package irvine.oeis.a091;

import irvine.oeis.triangle.Inverse;

/**
 * A091603 Matrix inverse of triangle A091602.
 * @author Gregory Morse
 */
public class A091603 extends Inverse {

  /** Construct the sequence. */
  public A091603() {
    super(1, new A091602());
  }
}
