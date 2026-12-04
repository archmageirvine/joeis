package irvine.oeis.a190;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A190918 Number of permutations of n copies of 1..4 introduced in order 1..4 with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A190918 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A190918() {
    super(1, Layout.ALPHABET, 4, false);
  }
}
