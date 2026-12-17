package irvine.oeis.a190;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A190175 The Goebel-Matula numbers of the rooted trees having only vertices of odd degree.
 * @author Gregory Morse
 */
public class A190175 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A190175() {
    super(1, 1, n -> new MatulaTree(n).nodes().allMatch(v -> (v.degree() & 1) != 0));
  }
}
