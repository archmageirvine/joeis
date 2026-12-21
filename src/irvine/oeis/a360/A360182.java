package irvine.oeis.a360;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A360182 Number of partitions of [n] where each block size occurs at most twice.
 * @author Gregory Morse
 */
public class A360182 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A360182() {
    super(1, false, (k, j) -> j <= 2);
  }
}
