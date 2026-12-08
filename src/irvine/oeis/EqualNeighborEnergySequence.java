package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts square arrays of nonnegative squares with a given sum and no isolated value.
 * @author Gregory Morse
 */
public class EqualNeighborEnergySequence extends AbstractSequence {
  private final int mEnergy;
  private int mN = 1;
  private EqualNeighborEnergyShapes mShapes;
  private EqualNeighborEnergyShapes mNonbinary;

  /**
   * Define the fixed sum.
   * @param energy sum of the entries
   */
  public EqualNeighborEnergySequence(final int energy) {
    super(2);
    mEnergy = energy;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    if (mEnergy == 11 && n >= 7) {
      final EqualNeighborEnergyFrontier binary = new EqualNeighborEnergyFrontier(n, mEnergy, true);
      if (binary.fits()) {
        // A nonbinary board contains one 4-domino and a component of three 1s.
        if (mNonbinary == null) {
          mNonbinary = new EqualNeighborEnergyShapes(mEnergy, true);
        }
        return binary.count().add(mNonbinary.count(n));
      }
    }
    final EqualNeighborEnergyFrontier frontier = new EqualNeighborEnergyFrontier(n, mEnergy);
    if (frontier.fits() && !(mEnergy <= 10 && n >= 7)) {
      return frontier.count();
    }
    if (mShapes == null) {
      mShapes = new EqualNeighborEnergyShapes(mEnergy);
    }
    return mShapes.count(n);
  }
}
