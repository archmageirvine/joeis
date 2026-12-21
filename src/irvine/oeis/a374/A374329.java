package irvine.oeis.a374;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A374329 Number of partitions of [n] such that the number of blocks of size k is a multiple or a divisor of k for every k.
 * @author Gregory Morse
 */
public class A374329 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A374329() {
    super(1, false, (k, j) -> j % k == 0 || k % j == 0);
  }
}
