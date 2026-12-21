package irvine.oeis.a127;

import irvine.oeis.PartialSumSequence;

/**
 * A127255 Partial sums of A127252.
 * @author Gregory Morse
 */
public class A127255 extends PartialSumSequence {

  /** Construct the sequence. */
  public A127255() {
    super(0, new A127252());
  }
}
