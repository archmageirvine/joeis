package irvine.oeis.a372;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A372545 Number of permutations of [n] such that the number of cycles of length k is a multiple or a divisor of k for every k.
 * @author Gregory Morse
 */
public class A372545 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A372545() {
    super(1, true, (k, j) -> j % k == 0 || k % j == 0);
  }
}
