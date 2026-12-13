package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.HexagonalPrimeNeighbors;
import irvine.oeis.LambdaSequence;

/**
 * A327893 Minesweeper sequence of positive integers arranged in a hexagonal spiral.
 * @author Gregory Morse
 */
public class A327893 extends LambdaSequence {

  /** Construct the sequence. */
  public A327893() {
    super(1, n -> Z.valueOf(n).isProbablePrime() ? Z.NEG_ONE : Z.valueOf(HexagonalPrimeNeighbors.count(n - 1, 1, 1)));
  }
}
