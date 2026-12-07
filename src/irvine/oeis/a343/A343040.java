package irvine.oeis.a343;

import irvine.math.z.MixedRadixLunar;
import irvine.oeis.triangle.MixedRadixSquare;

/**
 * A343040 Array T(n, k), n, k &gt;= 0, read by antidiagonals; lunar addition table for the factorial base.
 * @author Gregory Morse
 */
public class A343040 extends MixedRadixSquare {

  /** Construct the sequence. */
  public A343040() {
    super(1, (n, k) -> MixedRadixLunar.add(n, k, false));
  }
}
