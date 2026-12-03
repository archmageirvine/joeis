package irvine.oeis.a343;

import irvine.math.z.MixedRadixLunar;
import irvine.oeis.triangle.MixedRadixSquare;

/**
 * A343046 Array T(n, k), n, k &gt;= 0, read by antidiagonals; lunar multiplication table for the primorial base.
 * @author Gregory Morse
 */
public class A343046 extends MixedRadixSquare {

  /** Construct the sequence. */
  public A343046() {
    super(1, (n, k) -> MixedRadixLunar.multiply(n, k, true));
  }
}
