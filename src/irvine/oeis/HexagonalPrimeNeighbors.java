package irvine.oeis;

import irvine.factor.prime.Fast;
import irvine.math.lattice.EisensteinSpiralGeometry;

/**
 * Count prime neighbors on a consecutively or arithmetically labeled hexagonal spiral.
 * @author Gregory Morse
 */
public final class HexagonalPrimeNeighbors {

  private static final Fast PRIME = new Fast();

  private HexagonalPrimeNeighbors() {
  }

  /**
   * Count prime labels adjacent to a cell.
   * @param index spiral index, starting at zero
   * @param start label of the center cell
   * @param step difference between consecutive labels
   * @return number of prime neighbors
   */
  public static int count(final long index, final int start, final int step) {
    int count = 0;
    for (final long k : EisensteinSpiralGeometry.neighbors(index)) {
      if (PRIME.isPrime(Math.addExact(start, Math.multiplyExact(step, k)))) {
        ++count;
      }
    }
    return count;
  }

  /**
   * Test that all six neighbors are composite.
   * @param index spiral index, starting at zero
   * @param start label of the center cell
   * @param step difference between consecutive labels
   * @return true if all neighbors are composite
   */
  public static boolean allComposite(final long index, final int start, final int step) {
    for (final long k : EisensteinSpiralGeometry.neighbors(index)) {
      final long label = Math.addExact(start, Math.multiplyExact(step, k));
      if (label < 4 || PRIME.isPrime(label)) {
        return false;
      }
    }
    return true;
  }
}
