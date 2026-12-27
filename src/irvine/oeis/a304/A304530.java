package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A304530 Positions of odd terms in A304531.
 * @author Gregory Morse
 */
public class A304530 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A304530() {
    super(1, 1, new A304531(), Z::isOdd);
  }
}
