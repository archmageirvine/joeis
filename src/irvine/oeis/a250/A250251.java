package irvine.oeis.a250;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.IntersectionSequence;

/**
 * A250251 Fixed points of A250249 and A250250.
 * @author Gregory Morse
 */
public class A250251 extends IntersectionSequence {

  /** Construct the sequence. */
  public A250251() {
    super(1, new FixedPointPositionSequence(1, new A250249(), 1), new FixedPointPositionSequence(1,
            new A250250(), 1));
  }
}
