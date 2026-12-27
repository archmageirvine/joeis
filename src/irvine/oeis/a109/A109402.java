package irvine.oeis.a109;

import irvine.oeis.PartialSumSequence;

/**
 * A109402 Partial sums of A109400.
 * @author Gregory Morse
 */
public class A109402 extends PartialSumSequence {

  /** Construct the sequence. */
  public A109402() {
    super(1, new A109400());
  }
}
