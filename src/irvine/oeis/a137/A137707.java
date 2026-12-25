package irvine.oeis.a137;

import irvine.oeis.triangle.WythoffRows;
import irvine.oeis.triangle.WythoffRows.Array;

/**
 * A137707 Secondary Wythoff Array read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A137707 extends Array {

  /** Construct the sequence. */
  public A137707() {
    super((n, k) -> WythoffRows.value(n / 2 + (n & 1), k).multiply2().subtract(n & 1));
  }
}
