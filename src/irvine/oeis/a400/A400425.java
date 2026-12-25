package irvine.oeis.a400;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A400425 Number of permutations of [n] whose distinct cycle lengths have equal multiplicities.
 * @author Gregory Morse
 */
public class A400425 extends RowSumSequence {

  /** Construct the sequence. */
  public A400425() {
    super(new A400421());
  }
}
