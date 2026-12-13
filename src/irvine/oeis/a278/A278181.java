package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.HexagonalSpiralSum;

/**
 * A278181 Hexagonal spiral constructed on the nodes of the triangular net in which each new term is the sum of its neighbors.
 * @author Gregory Morse
 */
public class A278181 extends HexagonalSpiralSum {

  /** Construct the sequence. */
  public A278181() {
    super(0, false, false, Z.ONE);
  }
}
