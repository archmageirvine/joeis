package irvine.oeis.a207;

import irvine.oeis.triangle.DivisorRows;

/**
 * A207375 Irregular array read by rows in which row n lists the (one or two) central divisors of n in increasing order.
 * @author Gregory Morse
 */
public class A207375 extends DivisorRows {

  /** Construct the sequence. */
  public A207375() {
    super(1, 1, n -> center(divisors(n)));
  }
}
