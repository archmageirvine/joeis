package irvine.oeis.a322;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A322061 Number of permutations of n copies of 1..10 introduced in order 1..10 with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A322061 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A322061() {
    super(1, Layout.ALPHABET, 10, false);
  }
}
