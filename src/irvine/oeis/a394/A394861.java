package irvine.oeis.a394;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.PowerElementaryCoefficients;

/**
 * A394861 a(n) = Sum_{1&lt;= i &lt; j &lt; k &lt;= n} ( n!/(i*j*k) )^3.
 * @author Gregory Morse
 */
public class A394861 extends Sequence0 {
  private final Sequence mCoefficients = PowerElementaryCoefficients.column(3, 3);

  @Override
  public Z next() {
    return mCoefficients.next();
  }
}
