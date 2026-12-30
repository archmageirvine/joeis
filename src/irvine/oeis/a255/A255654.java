package irvine.oeis.a255;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a247.A247649;

/**
 * A255654 Partial sums of A247649.
 * @author Gregory Morse
 */
public class A255654 extends PartialSumSequence {

  /** Construct the sequence. */
  public A255654() {
    super(0, new A247649());
  }
}
