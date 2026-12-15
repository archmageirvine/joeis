package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;

/**
 * A188122
 * @author Gregory Morse
 */
public class A188122 extends SymmetricZeroSumArray {

  /** Construct the sequence. */
  public A188122() {
    super(Rule.NONZERO_DISTINCT);
  }
}
