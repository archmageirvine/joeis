package irvine.oeis.a130;

import irvine.math.z.PellConvergents;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A130226 Smallest integer x satisfying the Pell equation x^2-k*y^2=-1 for the values of k given in A031396.
 * @author Gregory Morse
 */
public class A130226 extends Sequence1 {

  private final boolean mX;
  private long mD = 0;

  /**
   * Construct the sequence.
   * @param x select the numerator rather than the denominator
   */
  protected A130226(final boolean x) {
    mX = x;
  }

  /** Construct the sequence. */
  public A130226() {
    this(true);
  }

  @Override
  public Z next() {
    if (++mD == 1) {
      return mX ? Z.ZERO : Z.ONE;
    }
    while (Z.valueOf(mD).isSquare() || !PellConvergents.hasNorm(mD, -1)) {
      ++mD;
    }
    final PellConvergents cf = new PellConvergents(mD);
    Z u = mX ? Z.ZERO : Z.ONE;
    Z v = mX ? Z.ONE : Z.ZERO;
    do {
      final Z t = v.multiply(cf.step()).add(u);
      u = v;
      v = t;
    } while (cf.norm() != -1);
    return v;
  }
}
