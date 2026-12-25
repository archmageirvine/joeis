package irvine.oeis.a395;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.PowerElementaryCoefficients;

/**
 * A395068 a(n) = Sum_{1 &lt;= i &lt; j &lt;= n} ( n!/(i*j) )^4.
 * @author Gregory Morse
 */
public class A395068 extends Sequence0 {
  private final Sequence mCoefficients = PowerElementaryCoefficients.column(4, 2);

  @Override
  public Z next() {
    return mCoefficients.next();
  }
}
