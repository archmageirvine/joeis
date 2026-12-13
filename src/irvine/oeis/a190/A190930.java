package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190930 Number of permutations of n copies of 1..7 introduced in order 1..7 with no element equal to another within a distance of 4.
 * @author Gregory Morse
 */
public class A190930 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190930() {
    super(1, 7, 4, true);
  }
}
