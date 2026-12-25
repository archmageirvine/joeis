package irvine.oeis.a145;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A145705 Expansion of q^(1/4) * (eta(q^8) * eta(q^10) - eta(q^2) * eta(q^40)) / (eta(q^4) * eta(q^20)) in powers of q.
 * @author Gregory Morse
 */
public class A145705 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A145705() {
    super(0, 1, new int[] {0, 1}, new long[] {1, -1},
      "[4,-1;8,1;10,1;20,-1]", "[2,1;4,-1;20,-1;40,1]");
  }
}
