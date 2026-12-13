package irvine.oeis;

import java.util.Iterator;

import irvine.math.z.Z;
import irvine.math.zi.GaussianFactorization;
import irvine.math.zi.Zi;
import irvine.oeis.a002.A002144;
import irvine.oeis.a002.A002145;

/**
 * Iterate Gaussian primes by norm in a sector of the first quadrant.
 * @author Gregory Morse
 */
public final class GaussianPrimeIterator implements Iterator<Zi> {

  /** Sector and ordering at a tied norm. */
  public enum Sector {
    /** One prime per norm, with real part at least the imaginary part. */
    OCTANT,
    /** Exclude the positive imaginary axis and order ties by increasing real part. */
    OPEN_IMAGINARY_AXIS,
    /** Include both axes and order ties by increasing imaginary part. */
    CLOSED_QUADRANT
  }

  private final A002144 mSplit = new A002144();
  private final A002145 mInert = new A002145();
  private final Sector mSector;
  private Z mP = mSplit.next();
  private Z mQ = mInert.next();
  private Zi mPending = null;
  private boolean mFirst = true;

  /**
   * Create a prime iterator.
   * @param sector sector and tie ordering
   */
  public GaussianPrimeIterator(final Sector sector) {
    mSector = sector;
  }

  @Override
  public boolean hasNext() {
    return true;
  }

  @Override
  public Zi next() {
    if (mFirst) {
      mFirst = false;
      return new Zi(1, 1);
    }
    if (mPending != null) {
      final Zi p = mPending;
      mPending = null;
      return p;
    }
    if (mP.compareTo(mQ.square()) < 0) {
      final Zi p = GaussianFactorization.splitPrime(mP);
      mP = mSplit.next();
      final Zi swapped = new Zi(p.im(), p.re());
      if (mSector == Sector.OPEN_IMAGINARY_AXIS) {
        mPending = swapped;
        return p;
      }
      if (mSector == Sector.CLOSED_QUADRANT) {
        mPending = p;
      }
      return swapped;
    }
    final Zi p = new Zi(mQ);
    mQ = mInert.next();
    if (mSector == Sector.CLOSED_QUADRANT) {
      mPending = new Zi(Z.ZERO, p.re());
    }
    return p;
  }
}
