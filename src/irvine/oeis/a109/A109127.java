package irvine.oeis.a109;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A109127 Expansion of q^(-1/8) * (eta(q^3) - eta(q)^3) / 3 in powers of q.
 * @author Gregory Morse
 */
public class A109127 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A109127() {
    super(1, 3, new int[] {0, 0}, new long[] {1, -1},
      "[3,1]", "[1,3]");
  }
}
