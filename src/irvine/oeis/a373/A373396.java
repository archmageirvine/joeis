package irvine.oeis.a373;

import irvine.oeis.a296.A296548;
import irvine.oeis.triangle.Inverse;

/**
 * A373396 Matrix inverse of triangle A296548, read by rows.
 * @author Gregory Morse
 */
public class A373396 extends Inverse {

  /** Construct the sequence. */
  public A373396() {
    super(0, new A296548());
  }
}
