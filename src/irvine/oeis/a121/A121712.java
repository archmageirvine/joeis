package irvine.oeis.a121;

import irvine.oeis.PartialSumSequence;

/**
 * A121712 Partial sums of A121711.
 * @author Gregory Morse
 */
public class A121712 extends PartialSumSequence {

  /** Construct the sequence. */
  public A121712() {
    super(1, new A121711());
  }
}
