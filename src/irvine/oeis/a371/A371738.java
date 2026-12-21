package irvine.oeis.a371;

import irvine.oeis.FilterPositionSequence;

/**
 * A371738 Numbers with non-quanimous binary indices. Numbers whose binary indices have only one set partition with all equal block-sums.
 * @author Gregory Morse
 */
public class A371738 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A371738() {
    super(1, 1, new A371735().skip(), v -> v.intValueExact() == 1);
  }
}
