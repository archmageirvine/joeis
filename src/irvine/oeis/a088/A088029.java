package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088029 Smallest cube k such that k-1 is a squarefree number with n prime divisors.
 * @author Sean A. Irvine
 */
public class A088029 extends Sequence1 {

  private int mN = 0;
  private Z mBest = Z.ONE;

  /**
   * Search for a product of n distinct odd primes
   * whose successor is a square.
   * @param remaining number of primes still to select
   * @param start smallest permitted prime index (1-based)
   * @param prod current product
   */
  private void search(final int remaining, final int start, final Z prod) {
    if (remaining == 1) {
      for (int i = start; ; ++i) {
        final Z p = prod.multiply(Functions.PRIME.z(i));
        if (p.compareTo(mBest) >= 0) {
          break;
        }
        if (Predicates.CUBE.is(p.add(1))) {
          mBest = p;
        }
      }
    } else {
      for (int i = start; ; ++i) {
        Z lower = prod;
        for (int j = 0; j < remaining; ++j) {
          lower = lower.multiply(Functions.PRIME.z(i + j));
        }
        if (lower.compareTo(mBest) >= 0) {
          break;
        }
        search(remaining - 1, i + 1, prod.multiply(Functions.PRIME.z(i)));
      }
    }
  }

  protected Z select(final Z n) {
    return n;
  }

  @Override
  public Z next() {
    ++mN;
    mBest = mBest.multiply(1000); // heuristic
    search(mN, 1, Z.ONE);
    return select(mBest.add(1));
  }
}
