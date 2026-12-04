package irvine.oeis.a402;

import irvine.math.MemoryFunction1;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402430 Number of distinct ancestors of n in the directed acyclic graph on the positive integers in which every n &gt;= 2 has two parents: 1 and n-1 if n is even, (n-1)/2 and (n+1)/2 if n is odd.
 * @author Sean A. Irvine
 */
public class A402430 extends Sequence1 {

  private int mN = 0;
  private final MemoryFunction1<Z> mB = new MemoryFunction1<>() {
    @Override
    protected Z compute(final int n) {
      if (n <= 1) {
        return Z.ZERO;
      }
      if ((n & 1) == 0) {
        return get(n - 1).or(Z.ONE.shiftLeft(n - 1)).or(Z.TWO);
      }
      return get((n - 1) / 2).or(get((n + 1) / 2)).or(Z.ONE.shiftLeft((n - 1) / 2)).or(Z.ONE.shiftLeft((n + 1) / 2));
    }
  };


  @Override
  public Z next() {
    return Z.valueOf(mB.get(++mN).bitCount());
  }
}
