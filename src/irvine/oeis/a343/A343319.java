package irvine.oeis.a343;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A343319 Number of ways to partition n labeled elements into sets of different sizes of at least 4.
 * @author Gregory Morse
 */
public class A343319 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A343319() {
    super(1, false, (k, j) -> k >= 4 && j == 1);
  }
}
