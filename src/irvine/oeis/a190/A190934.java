package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190934 Number of permutations of n copies of 1..8 introduced in order 1..8 with no element equal to another within a distance of 3.
 * @author Gregory Morse
 */
public class A190934 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190934() {
    super(1, 8, 3, true);
  }
}
