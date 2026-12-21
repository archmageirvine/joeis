package irvine.oeis.a130;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A130220 Number of partitions of n-set in which number of blocks of size k is odd (or zero) for every k.
 * @author Gregory Morse
 */
public class A130220 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A130220() {
    super(1, false, (k, j) -> (j & 1) != 0);
  }
}
