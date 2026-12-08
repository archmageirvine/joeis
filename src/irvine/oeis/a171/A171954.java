package irvine.oeis.a171;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a181.A181391;

/**
 * A171954 Positions of 4's in A181391.
 * @author Gregory Morse
 */
public class A171954 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A171954() {
    super(1, 1, new A181391(), 4);
  }
}
