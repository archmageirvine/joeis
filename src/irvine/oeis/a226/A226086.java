package irvine.oeis.a226;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A226086 Expansion of (2 * eta(q^2)^24 - eta(q)^16 * eta(q^4)^8)^3 / (eta(q)^4 * eta(q^2) * eta(q^4)^6)^4 in powers of q.
 * @author Gregory Morse
 */
public class A226086 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A226086() {
    super(1, 1, new int[] {1, 1, 1, 1}, new long[] {8, -12, 6, -1},
      "[1,-16;2,68;4,-24]", "[2,44;4,-16]", "[1,16;2,20;4,-8]", "[1,32;2,-4]");
  }
}
