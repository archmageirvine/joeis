package irvine.oeis.a289;

import irvine.oeis.base.BinaryPairRewrite;

/**
 * A289010 Length of n-th iterate of the mapping 00-&gt;0010, 01-&gt;001, 10-&gt;011, starting with 00.
 * @author Gregory Morse
 */
public class A289010 extends BinaryPairRewrite {

  /** Construct the sequence. */
  public A289010() {
    super(0, "0010", "001", "011");
  }
}
