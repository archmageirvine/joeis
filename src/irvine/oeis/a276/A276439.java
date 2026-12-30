package irvine.oeis.a276;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;

/**
 * A276439 Partial sums of A276438.
 * @author Gregory Morse
 */
public class A276439 extends PrependSequence {

  /** Construct the sequence. */
  public A276439() {
    super(0, new PartialSumSequence(1, new A276438()), 0);
  }
}
