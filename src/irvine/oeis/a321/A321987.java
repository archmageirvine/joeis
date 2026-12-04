package irvine.oeis.a321;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A321987 Number of permutations of n copies of 1..9 introduced in order 1..9 with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A321987 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A321987() {
    super(1, Layout.ALPHABET, 9, false);
  }
}
