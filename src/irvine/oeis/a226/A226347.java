package irvine.oeis.a226;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A226347 Expansion of the unique normalized cusp form of Gamma_0(5) of weight 6 in powers of q.
 * @author Gregory Morse
 */
public class A226347 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A226347() {
    super(1, 1, new int[] {1, 2, 3}, new long[] {1, 9, 27},
      "[1,7;3,-1;5,7;15,-1]", "[1,5;3,1;5,5;15,1]", "[1,3;3,3;5,3;15,3]");
  }
}
