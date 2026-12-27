package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a065.A065090;

/**
 * A386963 Gaps between positions of odd terms in A065090.
 * @author Gregory Morse
 */
public class A386963 extends DifferenceSequence {

  /** Construct the sequence. */
  public A386963() {
    super(1, new FilterPositionSequence(1, 1, new A065090(), Z::isOdd));
  }
}
