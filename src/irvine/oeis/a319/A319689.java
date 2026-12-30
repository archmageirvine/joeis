package irvine.oeis.a319;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.Sequence1;
import irvine.oeis.a064.A064989;

/**
 * A319689 Number of distinct values of A078898 that occur when map x -&gt; A064989(x) is iterated, starting from x = n, until an even number is reached; a(1) = 0 by convention.
 * @author Gregory Morse
 */
public class A319689 extends Sequence1 {

  private final A064989 mShift = new A064989();
  private final EratosthenesFactorization mModel = new EratosthenesFactorization();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    final Set<Z> columns = new HashSet<>();
    Z t = mN;
    while (!t.isOne()) {
      final Z column = mModel.column(t, false);
      columns.add(column);
      // The first column consists of primes and is closed under the shift.
      if (t.isEven() || column.isOne()) {
        break;
      }
      t = mShift.a(t);
    }
    return Z.valueOf(columns.size());
  }
}
