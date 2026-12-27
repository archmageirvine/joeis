package irvine.oeis.a102;

import irvine.math.MemoryFunctionInt3;
import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A102726 Number of compositions of the integer n into positive parts that avoid a fixed pattern of three letters.
 * @author Sean A. Irvine
 */
public class A102726 extends Sequence0 {

  // After Alois P. Heinz

  private int mN = -1;
  private final MemoryFunctionInt3<Z> mB = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int m, final int t) {
      if (n == 0) {
        return Z.ONE;
      }
      return Integers.SINGLETON.sum(1, Math.min(n, t), i -> get(n - i, Functions.MIN.i(m, i, n - i), Functions.MIN.i(t, n - i, i > m ? i : t)));
    }
  };

  @Override
  public Z next() {
    return mB.get(++mN, mN, mN);
  }
}
