package irvine.oeis.a399;

import irvine.math.MemoryFunctionInt2;
import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.oeis.a000.A000720;

/**
 * A399820 Partial sums of A052434.
 * @author Gregory Morse
 */
public class A399820 extends Sequence2 {

  private final A000720 mPrimePi = new A000720();
  private final MemoryFunctionInt2<Z> mWeights = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int k, final int bits) {
      return Zeta.zeta(k + 1L).multiply(CR.valueOf(k)).inverse().getApprox(-bits);
    }
  };
  private long mN = 1;
  private Z mSum = Z.ZERO;

  /** Construct the sequence. */
  public A399820() {
    mPrimePi.next();
  }

  private Z riemannR(final CR logarithm) {
    for (int bits = 48; ; bits = Math.multiplyExact(bits, 2)) {
      final Z scale = Z.ONE.shiftLeft(bits);
      final Z half = scale.shiftRight(1);
      final Z log = logarithm.getApprox(-bits);
      final Z logLo = log.subtract(1);
      final Z logHi = log.add(1);
      Z lo = scale;
      Z hi = scale;
      Z termLo = scale;
      Z termHi = scale;
      // Gram series: 1 + sum log(n)^k/(k! * k * zeta(k+1)).
      // All fixed-point interval endpoints are rounded outwards.
      for (int k = 1; ; ++k) {
        termLo = termLo.multiply(logLo).shiftRight(bits).divide(k);
        termHi = termHi.multiply(logHi).subtract(1).shiftRight(bits).divide(k).add(1);
        final Z weight = mWeights.get(k, bits);
        lo = lo.add(termLo.multiply(weight.subtract(1)).shiftRight(bits));
        hi = hi.add(termHi.multiply(weight.add(1)).subtract(1).shiftRight(bits).add(1));
        if (termHi.compareTo(Z.TWO) <= 0 && logHi.multiply(2).compareTo(scale.multiply(k + 1L)) <= 0) {
          // Later unweighted terms decrease by at least 1/2, and all weights are <= 1.
          final Z rounded = lo.add(half).shiftRight(bits);
          if (rounded.equals(hi.add(termHi).add(half).shiftRight(bits))) {
            return rounded;
          }
          break;
        }
      }
    }
  }

  @Override
  public Z next() {
    mSum = mSum.add(riemannR(CR.valueOf(++mN).log())).subtract(mPrimePi.next());
    return mSum;
  }
}
