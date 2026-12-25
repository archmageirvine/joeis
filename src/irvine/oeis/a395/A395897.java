package irvine.oeis.a395;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.PowerElementaryCoefficients;

/**
 * A395897 a(n) = Sum_{1 &lt;= i &lt; j &lt; k &lt;= n} ( n!/(i*j*k) )^4.
 * @author Gregory Morse
 */
public class A395897 extends Sequence0 {
  private final Sequence mCoefficients = PowerElementaryCoefficients.column(4, 3);

  @Override
  public Z next() {
    return mCoefficients.next();
  }
}
