package irvine.oeis.a231;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A231962 Expansion of b(q)^3 - (1/3)*c(q)^3 in powers of q where b(), c() are cubic AGM theta functions.
 * @author Gregory Morse
 */
public class A231962 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A231962() {
    super(0, 1, new int[] {0, 1}, new long[] {1, -9},
      "[1,9;3,-3]", "[1,-3;3,9]");
  }
}
