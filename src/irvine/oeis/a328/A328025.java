package irvine.oeis.a328;

import irvine.oeis.triangle.DivisorRows;

/**
 * A328025 Irregular triangle read by rows where row n gives the differences between consecutive divisors of n in weakly decreasing order.
 * @author Gregory Morse
 */
public class A328025 extends DivisorRows {

  /** Construct the sequence. */
  public A328025() {
    super(1, 2, n -> differences(divisors(n), -1));
  }
}
