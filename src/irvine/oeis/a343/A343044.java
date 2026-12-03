package irvine.oeis.a343;

import irvine.math.z.MixedRadixLunar;
import irvine.oeis.triangle.MixedRadixSquare;

/**
 * A343044 Array T(n, k), n, k &gt;= 0, read by antidiagonals; lunar addition table for the primorial base.
 * @author Gregory Morse
 */
public class A343044 extends MixedRadixSquare {

  /** Construct the sequence. */
  public A343044() {
    super(1, (n, k) -> MixedRadixLunar.add(n, k, true));
  }
}
