package irvine.oeis.a190;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A190837 Number of permutations of 8 copies of 1..n introduced in order 1..n with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A190837 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A190837() {
    super(0, Layout.MULTIPLICITY, 8, false);
  }
}
