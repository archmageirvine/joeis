package irvine.oeis.a065;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.ContinuedFractionOfSqrtSequence;

/**
 * A065938 Position of sqrt(n) in the mapping N2QuQR1 given in A065936.
 * @author Gregory Morse
 */
public class A065938 extends A065658 {

  private int mN = 0;

  /** Construct the sequence. */
  public A065938() {
    setOffset(1);
  }

  private Q fraction(final int n) {
    final ContinuedFractionOfSqrtSequence cf = new ContinuedFractionOfSqrtSequence(0, n);
    final int period = cf.getPeriodLength();
    if (period == 0) {
      return Q.ZERO;
    }
    // Alternating runs starting with zeros: repeat an odd period twice.
    Z bits = Z.ZERO;
    long length = 0;
    for (int k = 0; k < ((period & 1) == 0 ? period : 2 * period); ++k) {
      final int run = cf.getPeriodElement(k % period);
      bits = bits.shiftLeft(run);
      if ((k & 1) != 0) {
        bits = bits.add(Z.ONE.shiftLeft(run).subtract(1));
      }
      length += run;
    }
    return new Q(bits, Z.ONE.shiftLeft(length).subtract(1));
  }

  Q map(final int root, final Q tail) {
    final Z den = Z.ONE.shiftLeft(root);
    return tail.add(den.subtract(1)).divide(den);
  }

  @Override
  public Z next() {
    return frac2PositionIn01SBTree(map(Functions.SQRT.i(++mN), fraction(mN)));
  }
}
