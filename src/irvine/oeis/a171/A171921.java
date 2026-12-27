package irvine.oeis.a171;

import irvine.oeis.DistinctSequence;

/**
 * A171921 New numbers in A171922 in order of appearance.
 * @author Gregory Morse
 */
public class A171921 extends DistinctSequence {

  /** Construct the sequence. */
  public A171921() {
    super(1, new A171922());
  }
}
