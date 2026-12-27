package irvine.oeis.a206;

import irvine.oeis.a173.A173519;

/**
 * A206240 Number of partitions of n^2-n into parts not greater than n.
 * @author Gregory Morse
 */
public class A206240 extends A173519 {

  /** Construct the sequence. */
  public A206240() {
    super(n -> Math.multiplyExact(n, n - 1));
  }
}
