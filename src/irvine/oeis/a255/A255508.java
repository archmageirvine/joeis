package irvine.oeis.a255;

import irvine.oeis.PartialSumSequence;

/**
 * A255508 Partial sums of A255437.
 * @author Gregory Morse
 */
public class A255508 extends PartialSumSequence {

  /** Construct the sequence. */
  public A255508() {
    super(1, new A255437());
  }
}
