package irvine.oeis.a374;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A374319 Number of partitions of [n] such that the number of blocks of size k is zero or a divisor of k for every k.
 * @author Gregory Morse
 */
public class A374319 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A374319() {
    super(1, false, (k, j) -> k % j == 0);
  }
}
