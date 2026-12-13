package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190829 Number of permutations of 3 copies of 1..n introduced in order 1..n with no element equal to another within a distance of 4.
 * @author Gregory Morse
 */
public class A190829 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190829() {
    super(1, 3, 4, false);
  }
}
