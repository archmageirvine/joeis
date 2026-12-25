package irvine.oeis.a289;

import irvine.oeis.base.BinaryPairRewrite;

/**
 * A289153 Length of n-th iterate of the mapping 00-&gt;0010, 01-&gt;100, 10-&gt;000 in A289235.
 * @author Gregory Morse
 */
public class A289153 extends BinaryPairRewrite {

  /** Construct the sequence. */
  public A289153() {
    super(0, "0010", "100", "000");
  }
}
