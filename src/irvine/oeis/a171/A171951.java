package irvine.oeis.a171;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a181.A181391;

/**
 * A171951 Positions of 1's in A181391.
 * @author Gregory Morse
 */
public class A171951 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A171951() {
    super(1, 1, new A181391(), 1);
  }
}
