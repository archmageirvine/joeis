package irvine.oeis.a227;

import irvine.oeis.triangle.Inverse;

/**
 * A227343 Matrix inverse of triangle A227342.
 * @author Gregory Morse
 */
public class A227343 extends Inverse {

  /** Construct the sequence. */
  public A227343() {
    super(0, new A227342());
  }
}
