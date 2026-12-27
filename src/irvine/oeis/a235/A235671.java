package irvine.oeis.a235;

import irvine.oeis.triangle.DivisorRows;

/**
 * A235671 Triangle read by rows in which row n lists the proper divisors of n in increasing order, 2n, and the proper divisors of n in decreasing order.
 * @author Gregory Morse
 */
public class A235671 extends DivisorRows {

  /** Construct the sequence. */
  public A235671() {
    super(1, 1, n -> sandwich(n, divisors(n)));
  }
}
