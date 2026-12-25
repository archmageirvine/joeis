package irvine.oeis.a182;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A182004 Expansion of q^(-1/4) * (eta(q^4) * eta(q^25) + eta(q) * eta(q^100))^2 / (eta(q^2) * eta(q^50)) in powers of q.
 * @author Gregory Morse
 */
public class A182004 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A182004() {
    super(0, 1, new int[] {0, 3, 6}, new long[] {1, 2, 1},
      "[2,-1;4,2;25,2;50,-1]", "[1,1;2,-1;4,1;25,1;50,-1;100,1]", "[1,2;2,-1;50,-1;100,2]");
  }
}
