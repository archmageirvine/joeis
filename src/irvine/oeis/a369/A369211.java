package irvine.oeis.a369;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005361;

/**
 * A369211 Numbers k such that A005361(k) = A005361(k+1).
 * @author Gregory Morse
 */
public class A369211 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A369211() {
    super(1, 1, new DifferenceSequence(new A005361()), Z::isZero);
  }
}
