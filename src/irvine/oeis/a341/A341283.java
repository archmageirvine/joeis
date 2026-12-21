package irvine.oeis.a341;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A341283 Number of ways to partition n labeled elements into sets of different sizes of at least 3.
 * @author Gregory Morse
 */
public class A341283 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A341283() {
    super(1, false, (k, j) -> k >= 3 && j == 1);
  }
}
