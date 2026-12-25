package irvine.oeis.a289;

import irvine.oeis.base.BinaryPairRewrite;

/**
 * A289000 Length of n-th iterate of the mapping 00-&gt;0010, 01-&gt;001, 10-&gt;001, starting with 00.
 * @author Gregory Morse
 */
public class A289000 extends BinaryPairRewrite {

  /** Construct the sequence. */
  public A289000() {
    super(0, "0010", "001", "001");
  }
}
