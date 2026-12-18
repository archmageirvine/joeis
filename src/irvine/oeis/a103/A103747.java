package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a102.A102370;

/**
 * A103747 Trajectory of 2 under repeated application of the map n -&gt; A102370(n).
 * @author Georg Fischer
 */
public class A103747 extends Sequence1 {

  private final A102370 mMap = new A102370();
  private Z mA = null;

  @Override
  public Z next() {
    mA = mA == null ? Z.TWO : mMap.a(mA);
    return mA;
  }
}
