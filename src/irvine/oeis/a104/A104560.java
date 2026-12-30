package irvine.oeis.a104;

import irvine.oeis.triangle.Inverse;

/**
 * A104560 Matrix inverse of triangle A104559, read by rows.
 * @author Gregory Morse
 */
public class A104560 extends Inverse {

  /** Construct the sequence. */
  public A104560() {
    super(0, new A104559());
  }
}
