package irvine.oeis.a394;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.PowerElementaryCoefficients;

/**
 * A394716 a(n) = Sum_{1 &lt;= i &lt; j &lt;= n} ( n!/(i*j) )^3.
 * @author Gregory Morse
 */
public class A394716 extends Sequence0 {
  private final Sequence mCoefficients = PowerElementaryCoefficients.column(3, 2);

  @Override
  public Z next() {
    return mCoefficients.next();
  }
}
