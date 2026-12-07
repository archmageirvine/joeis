package irvine.oeis.a190;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A190835 Number of permutations of 6 copies of 1..n introduced in order 1..n with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A190835 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A190835() {
    super(0, Layout.MULTIPLICITY, 6, false);
  }
}
