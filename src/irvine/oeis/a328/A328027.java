package irvine.oeis.a328;

import irvine.oeis.triangle.DivisorRows;

/**
 * A328027 Irregular triangle read by rows where row n lists, in weakly increasing order, the differences between consecutive divisors of n.
 * @author Gregory Morse
 */
public class A328027 extends DivisorRows {

  /** Construct the sequence. */
  public A328027() {
    super(1, 2, n -> differences(divisors(n), 1));
  }
}
