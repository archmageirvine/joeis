package irvine.oeis.a190;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A190932 Number of permutations of n copies of 1..8 introduced in order 1..8 with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A190932 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A190932() {
    super(1, Layout.ALPHABET, 8, false);
  }
}
