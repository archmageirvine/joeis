package irvine.oeis.a333;

import irvine.oeis.triangle.WythoffRows;
import irvine.oeis.triangle.WythoffRows.Array;

/**
 * A333028 Array consisting of the primitive rows of the Wythoff array (A035513), read by antidiagonals.
 * @author Gregory Morse
 */
public class A333028 extends Array {

  private A333028(final WythoffRows rows) {
    super(rows::primitive);
  }

  /** Construct the sequence. */
  public A333028() {
    this(new WythoffRows());
  }
}
