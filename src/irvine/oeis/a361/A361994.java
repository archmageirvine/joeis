package irvine.oeis.a361;

import irvine.oeis.triangle.WythoffRows;

/**
 * A361994 (2,2)-block array, B(2,1), of the Wythoff array (A035513), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A361994 extends A361974 {

  /** Construct the sequence. */
  public A361994() {
    super(2, 2, WythoffRows::value);
  }
}
