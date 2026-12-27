package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a179.A179016;

/**
 * A213733 Positions of odd numbers in A179016.
 * @author Gregory Morse
 */
public class A213733 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A213733() {
    super(1, 0, new A179016(), Z::isOdd);
  }
}
