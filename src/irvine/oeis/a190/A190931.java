package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190931 Number of permutations of n copies of 1..7 introduced in order 1..7 with no element equal to another within a distance of 5.
 * @author Gregory Morse
 */
public class A190931 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190931() {
    super(1, 7, 5, true);
  }
}
