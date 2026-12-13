package irvine.oeis.a117;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a115.A115975;

/**
 * A117245 Partial sums of A115975.
 * @author Gregory Morse
 */
public class A117245 extends PartialSumSequence {

  /** Construct the sequence. */
  public A117245() {
    super(1, new A115975());
  }
}
