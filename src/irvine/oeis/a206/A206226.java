package irvine.oeis.a206;

import irvine.oeis.a173.A173519;

/**
 * A206226 Number of partitions of n^2 into parts not greater than n.
 * @author Gregory Morse
 */
public class A206226 extends A173519 {

  /** Construct the sequence. */
  public A206226() {
    super(n -> Math.multiplyExact(n, n));
  }
}
