package irvine.oeis.a261;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A261278 Expansion of eta(q^3)^8 + 4 * eta(q^6)^8 in powers of q.
 * @author Gregory Morse
 */
public class A261278 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A261278() {
    super(1, 1, new int[] {1, 2}, new long[] {1, 4},
      "[3,8]", "[6,8]");
  }
}
