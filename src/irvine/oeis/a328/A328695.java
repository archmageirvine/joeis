package irvine.oeis.a328;

import irvine.oeis.triangle.WythoffRows;
import irvine.oeis.triangle.WythoffRows.Array;

/**
 * A328695 Rectangular array R read by descending antidiagonals:  divide to each even term of the Wythoff array (A035513) by 2, and delete all others.
 * @author Gregory Morse
 */
public class A328695 extends Array {

  private A328695(final WythoffRows rows) {
    super((n, k) -> rows.parity(n, k, false));
  }

  /** Construct the sequence. */
  public A328695() {
    this(new WythoffRows());
  }
}
