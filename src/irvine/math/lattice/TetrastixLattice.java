package irvine.math.lattice;

/**
 * Cubic lattice after removal of all vertices with three coordinates of the same parity.
 * The coordinates are translated by one along the first axis to put a vertex at the origin.
 * @author Gregory Morse
 */
public class TetrastixLattice extends CubicLattice {

  @Override
  public int neighbourCount(final long point) {
    return 4;
  }

  @Override
  public long neighbour(final long point, final int neighbourNumber) {
    final long x = (ordinate(point, 0) + 1) & 1;
    final long y = ordinate(point, 1) & 1;
    final long z = ordinate(point, 2) & 1;
    // Flipping the sole coordinate of the minority parity would enter a removed vertex.
    final int skip = x == y ? 4 : x == z ? 2 : 0;
    return super.neighbour(point, neighbourNumber >= skip ? neighbourNumber + 2 : neighbourNumber);
  }
}
