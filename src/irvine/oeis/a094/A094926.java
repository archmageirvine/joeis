package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.HexagonalSpiralSum;

/**
 * A094926 A hexagonal spiral Fibonacci sequence.
 * @author Gregory Morse
 */
public class A094926 extends HexagonalSpiralSum {

  /** Construct the sequence. */
  public A094926() {
    super(0, true, false, Z.ZERO, Z.ONE);
  }
}
