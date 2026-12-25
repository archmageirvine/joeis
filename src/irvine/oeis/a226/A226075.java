package irvine.oeis.a226;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A226075 Expansion of (eta(q) * eta(q^11))^2 + 2 * (eta(q^2) * eta(q^22))^2 in powers of q.
 * @author Gregory Morse
 */
public class A226075 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A226075() {
    super(1, 1, new int[] {1, 2}, new long[] {1, 2},
      "[1,2;11,2]", "[2,2;22,2]");
  }
}
