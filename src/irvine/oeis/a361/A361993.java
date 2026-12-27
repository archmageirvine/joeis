package irvine.oeis.a361;

import irvine.oeis.triangle.WythoffRows;

/**
 * A361993 (2,1)-block array, B(2,1), of the Wythoff array (A035513), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A361993 extends A361974 {

  /** Construct the sequence. */
  public A361993() {
    super(2, 1, WythoffRows::value);
  }
}
