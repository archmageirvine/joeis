package irvine.oeis.a298;

import irvine.oeis.a135.A135494;
import irvine.oeis.triangle.Inverse;

/**
 * A298673 Inverse matrix of A135494.
 * @author Gregory Morse
 */
public class A298673 extends Inverse {

  /** Construct the sequence. */
  public A298673() {
    super(1, new A135494());
  }
}
