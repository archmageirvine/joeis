package irvine.oeis.a171;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a181.A181391;

/**
 * A171952 Positions of 2's in A181391.
 * @author Gregory Morse
 */
public class A171952 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A171952() {
    super(1, 1, new A181391(), 2);
  }
}
