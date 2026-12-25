package irvine.oeis.a128;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A128486 Expansion of ((b(q)*c(q))^3 - 8*(b(q^2)*c(q^2))^3) / 27 in powers of q where b(), c() are cubic AGM theta functions.
 * @author Gregory Morse
 */
public class A128486 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A128486() {
    super(1, 1, new int[] {1, 2}, new long[] {1, -8},
      "[1,6;3,6]", "[2,6;6,6]");
  }
}
