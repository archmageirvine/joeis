package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A334073 Decimal expansion of Sum_{k &gt;= 1} e(k)/2^k, where e(k) = 1 if gpf(k+1) &gt; gpf(k) and 0 otherwise, and gpf(k) is the greatest prime dividing k (A006530).
 * @author Gregory Morse
 */
public class A334073 extends RapidRationalSum {

  /** Construct the sequence. */
  public A334073() {
    super(0, 1, -1, k -> Functions.GPF.l(k + 1) > Functions.GPF.l(k) ? new Q(Z.ONE, Z.ONE.shiftLeft(k)) : Q.ZERO);
  }
}
