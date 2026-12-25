package irvine.oeis.a288;

import irvine.oeis.base.BinaryPairRewrite;

/**
 * A288243 Length of n-th iterate of the mapping 00-&gt;1000, 10-&gt;011, starting with 00.
 * @author Gregory Morse
 */
public class A288243 extends BinaryPairRewrite {

  /** Construct the sequence. */
  public A288243() {
    super(0, "1000", null, "011");
  }
}
