package irvine.oeis.a288;

import irvine.oeis.base.BinaryPairRewrite;

/**
 * A288996 Length of n-th iterate of the mapping 00-&gt;0010, 01-&gt;001, 10-&gt;000, starting with 00.
 * @author Gregory Morse
 */
public class A288996 extends BinaryPairRewrite {

  /** Construct the sequence. */
  public A288996() {
    super(1, "0010", "001", "000");
  }
}
