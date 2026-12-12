package irvine.math.lattice;

/**
 * Diamond-type tetrahedral net specified by a periodic ABC bilayer stacking.
 * @author Gregory Morse
 */
public class DiamondPolytypeLattice extends CubicLattice {

  private final String mStacking;

  /**
   * Construct the net. The vertical coordinate is twice the bilayer index plus
   * zero for its lower atom and one for its upper atom.
   * @param stacking an ABC stacking period, with distinct adjacent letters
   */
  public DiamondPolytypeLattice(final String stacking) {
    if (stacking.length() < 2) {
      throw new IllegalArgumentException();
    }
    for (int j = 0; j < stacking.length(); ++j) {
      final char s = stacking.charAt(j);
      if (s < 'A' || s > 'C' || s == stacking.charAt((j + 1) % stacking.length())) {
        throw new IllegalArgumentException();
      }
    }
    mStacking = stacking;
  }

  @Override
  public int neighbourCount(final long point) {
    return 4;
  }

  @Override
  public long neighbour(final long point, final int neighbourNumber) {
    final long z = ordinate(point, 2);
    final long step = 2 * (z & 1) - 1;
    if (neighbourNumber == 0) {
      return point - step * Z1;
    }
    final long layer = z >> 1;
    final int from = mStacking.charAt(Math.floorMod(layer, mStacking.length()));
    final int to = mStacking.charAt(Math.floorMod(layer + step, mStacking.length()));
    // In a translation gauge with one vertical interlayer edge, the
    // other two shifts have the sign of the reverse ABC step.
    final long d = Math.floorMod(from - to, 3) == 1 ? 1 : -1;
    return point + step * Z1 + (neighbourNumber == 1 ? 0 : neighbourNumber == 2 ? d : d * Y1);
  }

  @Override
  public long distanceBound(final long point) {
    return Math.max(Math.abs(ordinate(point, 2)), Math.max(Math.abs(ordinate(point, 0)), Math.abs(ordinate(point, 1))));
  }
}
