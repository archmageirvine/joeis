package irvine.oeis.a008;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A008901 Trajectory of 90 under the map x -&gt; x/2 if x even, x -&gt; 3*x - 1 if x odd.
 * @author Sean A. Irvine
 */
public class A008901 extends Sequence0 {

  private Z mA = null;

  @Override
  public Z next() {
    mA = mA == null ? Z.valueOf(90) : mA.isEven() ? mA.divide2() : mA.multiply(3).subtract(1);
    return mA;
  }
}


