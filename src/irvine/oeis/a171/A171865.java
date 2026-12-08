package irvine.oeis.a171;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a181.A181391;

/**
 * A171865 Positions of 0's in A181391.
 * @author Gregory Morse
 */
public class A171865 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A171865() {
    super(1, 1, new A181391(), 0);
  }
}
