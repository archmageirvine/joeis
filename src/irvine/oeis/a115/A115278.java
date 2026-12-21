package irvine.oeis.a115;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A115278 Number of partitions of {1,...,2*n} into even sized blocks such that no block size is repeated.
 * @author Gregory Morse
 */
public class A115278 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A115278() {
    super(2, false, (k, j) -> (k & 1) == 0 && j == 1);
  }
}
