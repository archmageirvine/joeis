package irvine.oeis.a171;

import irvine.oeis.DifferenceSequence;

/**
 * A171868 First differences of A171865.
 * @author Gregory Morse
 */
public class A171868 extends DifferenceSequence {

  /** Construct the sequence. */
  public A171868() {
    super(1, new A171865());
  }
}
