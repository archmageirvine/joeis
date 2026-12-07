package irvine.oeis.a190;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A190923 Number of permutations of n copies of 1..6 introduced in order 1..6 with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A190923 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A190923() {
    super(1, Layout.ALPHABET, 6, false);
  }
}
