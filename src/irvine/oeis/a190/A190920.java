package irvine.oeis.a190;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A190920 Number of permutations of n copies of 1..5 introduced in order 1..5 with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A190920 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A190920() {
    super(1, Layout.ALPHABET, 5, false);
  }
}
