package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;

/**
 * A188002
 * @author Gregory Morse
 */
public class A188002 extends SymmetricZeroSumArray {

  /** Construct the sequence. */
  public A188002() {
    super(Rule.SIGNED_SQUARES);
  }
}
