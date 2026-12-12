package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A292938 Numbers n for which A292270(n) is a square.
 * @author Gregory Morse
 */
public class A292938 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A292938() {
    super(1, 0, new A292270(), Z::isSquare);
  }
}
