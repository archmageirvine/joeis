package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.oeis.triangle.DivisorRows;

/**
 * A280348 Irregular triangle read by rows in which row n lists the divisors of the sum of the divisors of n.
 * @author Gregory Morse
 */
public class A280348 extends DivisorRows {

  /** Construct the sequence. */
  public A280348() {
    super(1, 1, n -> divisors(Functions.SIGMA1.z(n)));
  }
}
