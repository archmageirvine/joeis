package irvine.oeis.a402;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402830 Positive integers k for which the product of the cyclotomic polynomials of orders 2 through k has only nonnegative coefficients.
 * @author Sean A. Irvine
 */
public class A402830 extends Sequence1 {

  // After Alper Ferudun

  private final ArrayList<Integer> mMu = new ArrayList<>();
  private final ArrayList<Z> mG = new ArrayList<>();
  private int mN = 0;

  /** Construct the sequence. */
  public A402830() {
    mMu.add(0);
    mMu.add(1);
    mG.add(Z.ONE);
  }

  @Override
  public Z next() {
    if (mN == 5466833) {
      return null; // sequence is finite
    }
    while (true) {
      ++mN;
      if (mN > 1) {
        // Compute the next Mobius function value.
        int sum = 0;
        for (int d = 1; d < mN; ++d) {
          if (mN % d == 0) {
            sum += mMu.get(d);
          }
        }
        mMu.add(-sum);
        // Extend the polynomial by phi(n) zero coefficients.
        final int phi = Functions.PHI.i(mN);
        for (int d = 0; d < phi; ++d) {
          mG.add(Z.ZERO);
        }
        // Apply the factors (1 - x^d) or 1/(1 - x^d).
        for (int d = 1; d <= mN; ++d) {
          if (mN % d != 0) {
            continue;
          }
          final int mu = mMu.get(mN / d);
          if (mu == 1) {
            // Multiply by (1 - x^d).
            for (int j = mG.size() - 1; j >= d; --j) {
              mG.set(j, mG.get(j).subtract(mG.get(j - d)));
            }
          } else if (mu == -1) {
            // Divide by (1 - x^d).
            for (int j = d; j < mG.size(); ++j) {
              mG.set(j, mG.get(j).add(mG.get(j - d)));
            }
          }
        }
      }
      // Check whether all coefficients are nonnegative.
      boolean nonnegative = true;
      for (final Z v : mG) {
        if (v.compareTo(Z.ZERO) < 0) {
          nonnegative = false;
          break;
        }
      }
      if (nonnegative) {
        return Z.valueOf(mN);
      }
    }
  }
}
