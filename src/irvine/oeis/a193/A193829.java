package irvine.oeis.a193;

import irvine.oeis.triangle.DivisorRows;

/**
 * A193829 Irregular triangle read by rows in which row n lists the differences between consecutive divisors of n.
 * @author Gregory Morse
 */
public class A193829 extends DivisorRows {

  /** Construct the sequence. */
  public A193829() {
    super(2, 2, n -> differences(divisors(n), 0));
  }
}
