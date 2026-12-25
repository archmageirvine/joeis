package irvine.oeis.a226;

import irvine.oeis.gf.EtaProductSumSequence;

/**
 * A226010 Expansion of u1 * (u1 + u4) * (u1^2 - 2 * u1 * u4 - u4^2) / eta(q^2)^4 in powers of q where u1 = eta(q)^8 and u4 = 32 * eta(q^4)^8.
 * @author Gregory Morse
 */
public class A226010 extends EtaProductSumSequence {

  /** Construct the sequence. */
  public A226010() {
    super(1, 1, new int[] {1, 2, 3, 4}, new long[] {1, -32, -3072, -32768},
      "[1,32;2,-4]", "[1,24;2,-4;4,8]", "[1,16;2,-4;4,16]", "[1,8;2,-4;4,24]");
  }
}
