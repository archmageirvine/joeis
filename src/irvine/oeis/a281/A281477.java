package irvine.oeis.a281;

import java.util.ArrayList;

import irvine.factor.prime.Fast;
import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A281477 Expansion of Sum_{k&gt;=1} x^(prime(k)^2)/(1 + x^(prime(k)^2)) * Product_{k&gt;=1} (1 + x^(prime(k)^2)).
 * @author Gregory Morse
 */
public class A281477 extends Sequence1 {

  private final ArrayList<Integer> mWeights = new ArrayList<>();
  private final Fast mPrime = new Fast();
  private int mP = 2;
  private int mN = 0;

  private final MemoryFunctionInt2<Z[]> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z[] compute(final int n, final int k) {
      if (n == 0) {
        return new Z[] {Z.ONE, Z.ZERO};
      }
      if (k == 0 || n < 0) {
        return new Z[] {Z.ZERO, Z.ZERO};
      }
      final Z[] absent = get(n, k - 1);
      final Z[] present = get(n - mWeights.get(k - 1), k - 1);
      // Selecting the new part adds one mark to every represented subset.
      return new Z[] {absent[0].add(present[0]), absent[1].add(present[1]).add(present[0])};
    }
  };

  @Override
  public Z next() {
    ++mN;
    if ((long) mP * mP == mN) {
      mWeights.add(mN);
      mP = (int) mPrime.nextPrime(mP);
    }
    return mCounts.get(mN, mWeights.size())[1];
  }
}
