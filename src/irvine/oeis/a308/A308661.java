package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.SymmetricSumRepresentations;
import irvine.oeis.a003.A003592;

/**
 * A308661 Number of ways to write 12*n+5 as (2^a*5^b)^2 + c^2 + d^2, where a,b,c,d are nonnegative integers with a &gt; 0 and c &lt;= d.
 * @author Gregory Morse
 */
public class A308661 extends Sequence0 {

  private final DirectSequence mSmooth = DirectSequence.create(0, new A003592());
  private final DirectSequence mCounts = DirectSequence.create(new SymmetricSumRepresentations(0, 2, Z::square, k -> mSmooth.a(k).multiply2().square()));
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.a(12 * ++mN + 5);
  }
}
