package irvine.oeis.a289;

import irvine.oeis.base.BinaryPairRewrite;

/**
 * A289168 Length of n-th iterate of the mapping 00-&gt;0010, 01-&gt;100, 10-&gt;001 in A289165.
 * @author Gregory Morse
 */
public class A289168 extends BinaryPairRewrite {

  /** Construct the sequence. */
  public A289168() {
    super(0, "0010", "100", "001");
  }
}
