package irvine.oeis.a093;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A093844 n-th row of the following triangle contains n terms of an arithmetic progression with the first term 1 such that the sum is the least possible n-th power. Sequence contains the leading diagonal.
 * @author Gregory Morse
 */
public class A093844 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A093844() {
    super(1, new A093845(), (n, v) -> v.multiply2().divide(n).subtract(1));
  }
}
