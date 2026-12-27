package irvine.oeis.a278;

import irvine.oeis.FilterPositionSequence;

/**
 * A278489 Nonleaves in the tree defined by edge relation A255131(child) = parent, the least squares beanstalk.
 * @author Gregory Morse
 */
public class A278489 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A278489() {
    super(0, 0, new A278216(), v -> !v.isZero());
  }
}
