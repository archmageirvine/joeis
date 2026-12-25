package irvine.oeis.a130;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A130539 Expansion of q^(-1/3) * a(q) * b(q) * c(q) / 3 in powers of q where a(), b(), c() are cubic AGM theta functions.
 * @author Gregory Morse
 */
public class A130539 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A130539() {
    super(0, 1, new int[] {0, 1}, new long[] {1, 9},
      "[1,5;3,1]", "[1,2;3,1;9,3]");
  }
}
