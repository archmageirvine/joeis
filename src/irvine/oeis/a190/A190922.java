package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190922 Number of permutations of n copies of 1..5 introduced in order 1..5 with no element equal to another within a distance of 3.
 * @author Gregory Morse
 */
public class A190922 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190922() {
    super(1, 5, 3, true);
  }
}
