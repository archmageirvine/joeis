package irvine.oeis.a321;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A321670 Number of permutations of 10 copies of 1..n introduced in order 1..n with no element equal to another within a distance of 1.
 * within a distance of 1.
 * @author Gregory Morse
 */
public class A321670 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A321670() {
    super(0, Layout.MULTIPLICITY, 10, false);
  }
}
