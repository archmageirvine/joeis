package irvine.oeis.a190;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A190836 Number of permutations of 7 copies of 1..n introduced in order 1..n with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A190836 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A190836() {
    super(0, Layout.MULTIPLICITY, 7, false);
  }
}
