package irvine.oeis.a361;

import irvine.oeis.triangle.WythoffRows;

/**
 * A361992 (1,2)-block array, B(1,2), of the Wythoff array (A035513), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A361992 extends A361974 {

  /** Construct the sequence. */
  public A361992() {
    super(1, 2, WythoffRows::value);
  }
}
