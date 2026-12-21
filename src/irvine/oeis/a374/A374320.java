package irvine.oeis.a374;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A374320 Number of partitions of [n] such that the number of blocks of size k is a multiple of k for every k.
 * @author Gregory Morse
 */
public class A374320 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A374320() {
    super(1, false, (k, j) -> j % k == 0);
  }
}
