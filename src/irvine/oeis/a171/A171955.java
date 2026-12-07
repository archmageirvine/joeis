package irvine.oeis.a171;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a181.A181391;

/**
 * A171955 Positions of 5's in A181391.
 * @author Gregory Morse
 */
public class A171955 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A171955() {
    super(1, 1, new A181391(), 5);
  }
}
