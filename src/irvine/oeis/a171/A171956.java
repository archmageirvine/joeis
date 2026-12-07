package irvine.oeis.a171;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a181.A181391;

/**
 * A171956 Positions of 6's in A181391.
 * @author Gregory Morse
 */
public class A171956 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A171956() {
    super(1, 1, new A181391(), 6);
  }
}
