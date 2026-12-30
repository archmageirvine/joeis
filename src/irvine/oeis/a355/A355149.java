package irvine.oeis.a355;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a351.A351743;

/**
 * A355149 Partial sums of A351743.
 * @author Gregory Morse
 */
public class A355149 extends PartialSumSequence {

  /** Construct the sequence. */
  public A355149() {
    super(1, new A351743());
  }
}
