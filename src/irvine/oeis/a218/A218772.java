package irvine.oeis.a218;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a213.A213729;

/**
 * A218772 Positions in the infinite trunk of beanstalk (see A179016) where the next node upwards is the smaller of the two possible branches.
 * @author Gregory Morse
 */
public class A218772 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A218772() {
    super(1, 0, new A213729().skip(1), 0);
  }
}
