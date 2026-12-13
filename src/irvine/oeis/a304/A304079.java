package irvine.oeis.a304;

import irvine.oeis.PartialSumSequence;

/**
 * A304079 Partial sums of A304077.
 * @author Gregory Morse
 */
public class A304079 extends PartialSumSequence {

  /** Construct the sequence. */
  public A304079() {
    super(0, new A304077());
  }
}
