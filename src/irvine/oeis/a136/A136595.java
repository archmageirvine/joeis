package irvine.oeis.a136;

import irvine.oeis.triangle.Inverse;

/**
 * A136595 Matrix inverse of triangle A136590.
 * @author Gregory Morse
 */
public class A136595 extends Inverse {

  /** Construct the sequence. */
  public A136595() {
    super(0, new A136590());
  }
}
