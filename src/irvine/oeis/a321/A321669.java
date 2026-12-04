package irvine.oeis.a321;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A321669 Number of permutations of 9 copies of 1..n introduced in order 1..n with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A321669 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A321669() {
    super(0, Layout.MULTIPLICITY, 9, false);
  }
}
