package irvine.oeis.a298;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a293.A293630;

/**
 * A298606 Partial sums of A293630.
 * @author Gregory Morse
 */
public class A298606 extends PartialSumSequence {

  /** Construct the sequence. */
  public A298606() {
    super(1, new A293630());
  }
}
