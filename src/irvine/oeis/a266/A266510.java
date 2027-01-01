package irvine.oeis.a266;

import irvine.oeis.PartialSumSequence;

/**
 * A266510 Partial sums of A266509.
 * @author Gregory Morse
 */
public class A266510 extends PartialSumSequence {

  /** Construct the sequence. */
  public A266510() {
    super(1, new A266509());
  }
}
