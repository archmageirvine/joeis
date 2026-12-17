package irvine.oeis.gf;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000594;

/**
 * Theta series of a Niemeier lattice.
 * @author Gregory Morse
 */
public class NiemeierThetaSeries extends Sequence0 {

  private final A000594 mTau = new A000594();
  private final long mRoots;
  private long mN = -1;

  /**
   * Construct the sequence.
   * @param h common Coxeter number of the root system
   */
  public NiemeierThetaSeries(final int h) {
    mRoots = 24L * h;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // The theta series is E_12 + (24h - 65520/691) * Delta.
    final Z tau = mTau.next();
    return Jaguar.factor(mN).sigma(11).subtract(tau).multiply(65520).divide(691).add(tau.multiply(mRoots));
  }
}
