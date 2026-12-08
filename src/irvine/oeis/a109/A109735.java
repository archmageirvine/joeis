package irvine.oeis.a109;

import irvine.oeis.PartialSumSequence;

/**
 * A109735 Partial sums of A109890.
 * @author Gregory Morse
 */
public class A109735 extends PartialSumSequence {

  /** Construct the sequence. */
  public A109735() {
    super(1, new A109890());
  }
}
