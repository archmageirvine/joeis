package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a353.A353459;

/**
 * A359470 Positions of odd terms in A353459.
 * @author Gregory Morse
 */
public class A359470 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A359470() {
    super(1, 1, new A353459(), Z::isOdd);
  }
}
