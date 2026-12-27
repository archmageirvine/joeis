package irvine.oeis.a167;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a137.A137442;

/**
 * A167390 Partial sums of A137442.
 * @author Gregory Morse
 */
public class A167390 extends PartialSumSequence {

  /** Construct the sequence. */
  public A167390() {
    super(1, new A137442());
  }
}
