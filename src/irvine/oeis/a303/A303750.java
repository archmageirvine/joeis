package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A303750 Positions of odd terms in A303751.
 * @author Gregory Morse
 */
public class A303750 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A303750() {
    super(1, 1, new A303751(), Z::isOdd);
  }
}
