package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Coordination numbers of classical root lattices, read by upward antidiagonals.
 * @author Gregory Morse
 */
public class RootLatticeCoordination extends UpperLeftTriangle {

  /** Type of the root lattice. */
  public enum Type {
    /** Lattice A. */
    A,
    /** Lattice B. */
    B,
    /** Lattice C. */
    C,
    /** Lattice D. */
    D
  }

  private final Type mType;

  /**
   * Construct the array.
   * @param offset sequence offset
   * @param rank first rank
   * @param type type of root lattice
   */
  protected RootLatticeCoordination(final int offset, final int rank, final Type type) {
    super(offset, rank, 0, 1);
    mType = type;
    hasRAM(true);
  }

  private Z numerator(final int n, final int j) {
    switch (mType) {
      case A:
        return Binomial.binomial(n, j).square();
      case B:
        return Binomial.binomial(2L * n + 1, 2L * j).subtract(Binomial.binomial(n, j).multiply(2L * j));
      case C:
        return Binomial.binomial(2L * n, 2L * j);
      case D:
        return Binomial.binomial(2L * n, 2L * j).subtract(Binomial.binomial(n - 2, j - 1).multiply(2L * n));
      default:
        throw new UnsupportedOperationException();
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    if (n == 0) {
      return Z.ZERO;
    }
    // Multiply the growth polynomial by the series for (1-x)^(-n).
    Z count = Z.ZERO;
    for (int j = 0; j <= Math.min(n, k); ++j) {
      count = count.add(numerator(n, j).multiply(Binomial.binomial((long) n + k - j - 1, k - j)));
    }
    return count;
  }
}
