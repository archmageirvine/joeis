package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190834 Number of permutations of 5 copies of 1..n introduced in order 1..n with no element equal to another within a distance of 2.
 * @author Gregory Morse
 */
public class A190834 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190834() {
    super(1, 5, 2, false);
  }
}
