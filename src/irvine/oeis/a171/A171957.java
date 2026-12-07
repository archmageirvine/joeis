package irvine.oeis.a171;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a181.A181391;

/**
 * A171957 Partial sums of A181391.
 * @author Gregory Morse
 */
public class A171957 extends PartialSumSequence {

  /** Construct the sequence. */
  public A171957() {
    super(1, new A181391());
  }
}
