package irvine.oeis.a074;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A074246 Triangle of coefficients, read by rows, where the n-th row forms the polynomial P(n,x) = {Sum_{k=1..n} 1/(k+x)}*{Product_{k=1..n} (k+x)}.
 * @author Sean A. Irvine
 */
public class A074246 extends Sequence1 {

  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    // Differentiate the rising factorial (x + 1)...(x + n).
    return Functions.STIRLING1.z(mN + 1, mK + 1).abs().multiply(mK);
  }
}
