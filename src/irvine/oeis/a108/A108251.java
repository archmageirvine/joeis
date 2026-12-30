package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A108251 Numbers n such that googol - n is prime.
 * @author Gregory Morse
 */
public class A108251 extends Sequence1 {

  private final Z mCenter;
  private final boolean mBelow;
  private Z mP;

  /** Construct the sequence. */
  public A108251() {
    this(Z.TEN.pow(100), true);
  }

  /**
   * Distances to successive primes on one side of a fixed integer.
   * @param center reference integer
   * @param below search below the reference integer
   */
  protected A108251(final Z center, final boolean below) {
    mCenter = center;
    mBelow = below;
    mP = center;
  }

  @Override
  public Z next() {
    do {
      if (mBelow && mP.compareTo(Z.TWO) <= 0) {
        return null;
      }
      mP = mBelow ? mP.subtract(1) : mP.add(1);
    } while (!mP.bigIntegerValue().isProbablePrime(100));
    return mP.subtract(mCenter).abs();
  }
}
