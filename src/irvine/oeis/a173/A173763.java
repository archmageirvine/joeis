package irvine.oeis.a173;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A173763 Expansion of (eta(q^2)^7 / eta(q^4)^2)^4 + 16 * (eta(q)^2 * eta(q^2) * eta(q^4)^2)^4 in powers of q.
 * @author Gregory Morse
 */
public class A173763 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A173763() {
    super(1, 1, new int[] {1, 2}, new long[] {1, 16},
      "[2,28;4,-8]", "[1,8;2,4;4,8]");
  }
}
