package irvine.oeis.a343;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A343542 Number of ways to partition n labeled elements into sets of different sizes of at least 5.
 * @author Gregory Morse
 */
public class A343542 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A343542() {
    super(1, false, (k, j) -> k >= 5 && j == 1);
  }
}
