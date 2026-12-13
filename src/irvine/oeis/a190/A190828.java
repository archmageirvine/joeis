package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190828 Number of permutations of 3 copies of 1..n introduced in order 1..n with no element equal to another within a distance of 3.
 * @author Gregory Morse
 */
public class A190828 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190828() {
    super(1, 3, 3, false);
  }
}
