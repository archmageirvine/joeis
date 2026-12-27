package irvine.oeis.a351;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a352.A352717;

/**
 * A351628 Partial sums of A352717.
 * @author Gregory Morse
 */
public class A351628 extends PartialSumSequence {

  /** Construct the sequence. */
  public A351628() {
    super(1, new A352717());
  }
}
