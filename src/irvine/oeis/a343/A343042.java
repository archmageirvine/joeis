package irvine.oeis.a343;

import irvine.math.z.MixedRadixLunar;
import irvine.oeis.triangle.MixedRadixSquare;

/**
 * A343042 Array T(n, k), n, k &gt;= 0, read by antidiagonals; lunar multiplication table for the factorial base.
 * @author Gregory Morse
 */
public class A343042 extends MixedRadixSquare {

  /** Construct the sequence. */
  public A343042() {
    super(1, (n, k) -> MixedRadixLunar.multiply(n, k, false));
  }
}
