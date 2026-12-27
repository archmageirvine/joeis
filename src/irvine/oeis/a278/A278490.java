package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A278490 Leaves in the tree defined by edge relation A255131(child) = parent, the least squares beanstalk.
 * @author Gregory Morse
 */
public class A278490 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A278490() {
    super(1, 0, new A278216(), Z::isZero);
  }
}
