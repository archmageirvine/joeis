package irvine.oeis.a119;

import java.util.BitSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A119018 a(1) = 1; a(n) is the smallest number not yet used that is not relatively prime to n nor relatively prime to a(n-1).
 * @author Gregory Morse
 */
public class A119018 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mN = 0;
  private int mLast = 0;

  @Override
  public Z next() {
    if (++mN <= 2) {
      mLast = mN;
    } else {
      int best = Integer.MAX_VALUE;
      final Z[] factors = Jaguar.factor(mLast).toZArray();
      for (final Z p : Jaguar.factor(mN).toZArray()) {
        for (final Z q : factors) {
          final long step = p.equals(q) ? p.longValueExact() : p.longValueExact() * q.longValueExact();
          long k = step;
          while (k < best && mUsed.get((int) k)) {
            k += step;
          }
          if (k < best) {
            best = (int) k;
          }
        }
      }
      if (best == Integer.MAX_VALUE) {
        throw new ArithmeticException();
      }
      mLast = best;
    }
    mUsed.set(mLast);
    return Z.valueOf(mLast);
  }
}
