package irvine.oeis.a289;

import irvine.oeis.base.BinaryPairRewrite;

/**
 * A289019 Length of n-th iterate of the mapping 00-&gt;0010, 01-&gt;010, 10-&gt;000, starting with 00.
 * @author Gregory Morse
 */
public class A289019 extends BinaryPairRewrite {

  /** Construct the sequence. */
  public A289019() {
    super(1, "0010", "010", "000");
  }
}
