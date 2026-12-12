package irvine.oeis.a302;

import irvine.oeis.PartialSumSequence;

/**
 * A302868 Partial sums of A302841.
 * @author Gregory Morse
 */
public class A302868 extends PartialSumSequence {

  /** Construct the sequence. */
  public A302868() {
    super(0, new A302841());
  }
}
