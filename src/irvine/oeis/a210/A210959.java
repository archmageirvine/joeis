package irvine.oeis.a210;

import irvine.oeis.triangle.DivisorRows;

/**
 * A210959 Triangle read by rows in which row n lists the divisors of n starting with 1, n, the second smallest divisor of n, the second largest divisor of n, the third smallest divisor of n, the third largest divisor of n, and so on.
 * @author Gregory Morse
 */
public class A210959 extends DivisorRows {

  /** Construct the sequence. */
  public A210959() {
    super(1, 1, n -> alternate(divisors(n)));
  }
}
