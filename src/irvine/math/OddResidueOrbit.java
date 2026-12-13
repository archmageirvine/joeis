package irvine.math;

/**
 * Orbit of 1 under x -> oddPart(x + m) for a positive odd modulus m.
 * @author Gregory Morse
 */
public final class OddResidueOrbit {

  private final long mModulus;
  private long mValue = 1;

  /**
   * Construct an orbit.
   * @param n half the modulus minus one half, so m = 2*n+1
   */
  public OddResidueOrbit(final long n) {
    mModulus = Math.addExact(Math.multiplyExact(2, n), 1);
  }

  /**
   * Advance to the next odd residue.
   * @return exponent of two removed in this step
   */
  public int advance() {
    final long v = Math.addExact(mModulus, mValue);
    final int k = Long.numberOfTrailingZeros(v);
    mValue = v >>> k;
    return k;
  }

  /**
   * Current odd residue.
   * @return residue in the orbit
   */
  public long value() {
    return mValue;
  }
}
