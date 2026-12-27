package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a276.A276573;

/**
 * A277014 Positions of squares in A276573.
 * @author Gregory Morse
 */
public class A277014 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A277014() {
    super(0, 0, new A276573(), Z::isSquare);
  }
}
