package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A269164
 * @author Gregory Morse
 */
public class A269164 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A269164() {
    super(1, 1, new A269162().skip(1), Z::isZero);
  }
}
