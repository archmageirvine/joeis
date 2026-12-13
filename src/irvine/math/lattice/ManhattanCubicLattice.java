package irvine.math.lattice;

/**
 * The cubic lattice oriented by the parity of the two transverse coordinates.
 * @author Gregory Morse
 */
public class ManhattanCubicLattice extends CubicLattice {

  @Override
  public int neighbourCount(final long point) {
    return 3;
  }

  @Override
  public long neighbour(final long point, final int neighbourNumber) {
    final long transverse = ordinate(point, (neighbourNumber + 1) % 3) + ordinate(point, (neighbourNumber + 2) % 3);
    return super.neighbour(point, 2 * neighbourNumber + (int) (transverse & 1));
  }
}
