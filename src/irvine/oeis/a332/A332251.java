package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A332251 a(n) is the real part of f(n) defined by f(0) = 0 and f(n+1) = f(n) + i^A000120(n) (where i denotes the imaginary unit). Sequence A332252 gives imaginary parts.
 * @author Gregory Morse
 */
public class A332251 extends Sequence0 {

  private final int mPhase;
  private long mN = 0;
  private Z mSum = Z.ZERO;

  /**
   * Select the component.
   * @param phase 0 for real, 1 for imaginary
   */
  protected A332251(final int phase) {
    mPhase = phase;
  }

  /** Construct the sequence. */
  public A332251() {
    this(0);
  }

  @Override
  public Z next() {
    final Z res = mSum;
    final int phase = (Long.bitCount(mN++) - mPhase) & 3;
    if ((phase & 1) == 0) {
      mSum = mSum.add(1 - phase);
    }
    return res;
  }
}
