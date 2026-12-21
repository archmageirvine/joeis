package irvine.oeis.a380;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a377.A377090;

/**
 * A380311 Partial sums of A377090.
 * @author Gregory Morse
 */
public class A380311 extends PartialSumSequence {

  /** Construct the sequence. */
  public A380311() {
    super(0, new A377090());
  }
}
