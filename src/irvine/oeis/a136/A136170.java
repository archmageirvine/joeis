package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PreviousRowPowerTriangle;

/**
 * A136170 Triangle T, read by rows, where row n of T = row n-1 of T^fibonacci(n) with appended '1' for n&gt;=1 starting with a single '1' in row 0.
 * @author Gregory Morse
 */
public class A136170 extends PreviousRowPowerTriangle {

  /** Construct the sequence. */
  public A136170() {
    super(n -> Functions.FIBONACCI.z(n).longValueExact(), false, false);
  }
}
