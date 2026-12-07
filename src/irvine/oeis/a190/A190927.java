package irvine.oeis.a190;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A190927 Number of permutations of n copies of 1..7 introduced in order 1..7 with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A190927 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A190927() {
    super(1, Layout.ALPHABET, 7, false);
  }
}
