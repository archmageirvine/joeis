package irvine.oeis.a304;

import irvine.oeis.PartialSumSequence;

/**
 * A304078 Partial sums of A304076.
 * @author Gregory Morse
 */
public class A304078 extends PartialSumSequence {

  /** Construct the sequence. */
  public A304078() {
    super(0, new A304076());
  }
}
