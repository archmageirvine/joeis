package irvine.oeis.a380;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a377.A377092;

/**
 * A380321 Partial sums of A377092.
 * @author Gregory Morse
 */
public class A380321 extends PartialSumSequence {

  /** Construct the sequence. */
  public A380321() {
    super(0, new A377092());
  }
}
