package irvine.oeis.a374;

import irvine.oeis.a195.A195582;
import irvine.oeis.a195.A195583;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A374811 Numerator of the expected height of a random binary search tree (BST) with n elements.
 * @author Gregory Morse
 */
public class A374811 extends PairTransformSequence {
  /** Construct the sequence. */
  public A374811() {
    super(0, new A195582(), new A195583(), (n, u, v) -> u.subtract(v));
  }
}
