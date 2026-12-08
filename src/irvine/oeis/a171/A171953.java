package irvine.oeis.a171;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a181.A181391;

/**
 * A171953 Positions of 3's in A181391.
 * @author Gregory Morse
 */
public class A171953 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A171953() {
    super(1, 1, new A181391(), 3);
  }
}
