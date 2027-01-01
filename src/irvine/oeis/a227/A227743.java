package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a173.A173318;

/**
 * A227743 Integers n for which A173318(n) is a square.
 * @author Gregory Morse
 */
public class A227743 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A227743() {
    super(1, 0, new A173318(), Z::isSquare);
  }
}
