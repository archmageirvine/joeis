package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.HexagonalSpiralSum;

/**
 * A278619 Hexagonal spiral constructed on the nodes of the triangular net in which each new term is the sum of its two largest neighbors in the structure.
 * @author Gregory Morse
 */
public class A278619 extends HexagonalSpiralSum {

  /** Construct the sequence. */
  public A278619() {
    super(0, false, true, Z.ONE);
  }
}
