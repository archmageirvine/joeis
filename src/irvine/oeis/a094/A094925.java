package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.HexagonalSpiralSum;

/**
 * A094925 A hexagonal spiral Fibonacci sequence.
 * @author Gregory Morse
 */
public class A094925 extends HexagonalSpiralSum {

  /** Construct the sequence. */
  public A094925() {
    super(1, true, false, Z.ONE);
  }
}
