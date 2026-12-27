package irvine.oeis.a351;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a350.A350682;

/**
 * A351167 Partial sums of A350682.
 * @author Gregory Morse
 */
public class A351167 extends PartialSumSequence {

  /** Construct the sequence. */
  public A351167() {
    super(1, new A350682());
  }
}
