package irvine.oeis.a153;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A153729 Expansion of q^(-1/3) * (eta(q)^8 + 32 * eta(q^4)^8) in powers of q.
 * @author Gregory Morse
 */
public class A153729 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A153729() {
    super(0, 1, new int[] {0, 1}, new long[] {1, 32},
      "[1,8]", "[4,8]");
  }
}
