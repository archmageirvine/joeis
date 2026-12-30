package irvine.oeis.a193;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.math.zi.Zi;
import irvine.oeis.AbstractSequence;

/**
 * A193377 Real part of g.f. C(x) that satisfies: C(x) = 1 + x*C(I*x)^2.
 * @author Gregory Morse
 */
public class A193377 extends AbstractSequence {

  private final List<Zi> mC = new ArrayList<>();
  private Zi mPhase = Zi.ONE;

  /** Construct the sequence. */
  public A193377() {
    this(0);
  }

  /**
   * Construct the sequence.
   * @param offset first coefficient
   */
  protected A193377(final int offset) {
    super(offset);
    for (int k = 0; k < offset; ++k) {
      nextCoefficient();
    }
  }

  /**
   * Advance the complex series.
   * @return next coefficient
   */
  protected final Zi nextCoefficient() {
    final int n = mC.size();
    if (n == 0) {
      mC.add(Zi.ONE);
      return Zi.ONE;
    }
    Zi sum = Zi.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(mC.get(k).multiply(mC.get(n - 1 - k)));
    }
    mC.add(sum.multiply(mPhase));
    mPhase = mPhase.multiply(Zi.I);
    return mC.get(n);
  }

  @Override
  public Z next() {
    return nextCoefficient().re();
  }
}
