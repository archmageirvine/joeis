package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A291123 Number of ways to write 4*n+1 as (p-1)^2 + q^2 + r^2, where p is prime and q and r are nonnegative integers with q &lt;= r.
 * @author Gregory Morse
 */
public class A291123 extends Sequence0 {

  private final DirectSequence mCounts = DirectSequence.create(new SymmetricSumRepresentations(0, 2, Z::square, k -> Functions.PRIME.z(k.add(1)).subtract(1).square()));
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.a(4 * ++mN + 1);
  }
}
