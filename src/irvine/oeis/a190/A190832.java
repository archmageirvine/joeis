package irvine.oeis.a190;

import irvine.oeis.SeparatedMultisetWords;

/**
 * A190832 Number of permutations of 4 copies of 1..n introduced in order 1..n with no element equal to another within a distance of 3.
 * @author Gregory Morse
 */
public class A190832 extends SeparatedMultisetWords {

  /** Construct the sequence. */
  public A190832() {
    super(1, 4, 3, false);
  }
}
