package irvine.oeis.a369;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A369923 Array read by antidiagonals: A(n,k) is the number of permutations of n copies of 1..k with values introduced in order and without cyclically adjacent elements equal.
 * introduced in order and without cyclically adjacent elements equal.
 * @author Gregory Morse
 */
public class A369923 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A369923() {
    super(1, Layout.ANTIDIAGONAL, 0, true);
  }
}
