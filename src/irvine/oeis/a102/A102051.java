package irvine.oeis.a102;

import irvine.oeis.a101.A101275;
import irvine.oeis.triangle.Inverse;

/**
 * A102051 Matrix inverse of triangle A101275 (number of Schr\u00f6der paths).
 * @author Gregory Morse
 */
public class A102051 extends Inverse {

  /** Construct the sequence. */
  public A102051() {
    super(0, new A101275());
  }
}
