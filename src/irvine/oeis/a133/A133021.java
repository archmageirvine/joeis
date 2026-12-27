package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.oeis.triangle.DivisorRows;

/**
 * A133021 Irregular triangle read by rows: row n lists divisors of n-th Fibonacci number A000045(n).
 * @author Gregory Morse
 */
public class A133021 extends DivisorRows {

  /** Construct the sequence. */
  public A133021() {
    super(1, 1, n -> divisors(Functions.FIBONACCI.z(n)));
  }
}
