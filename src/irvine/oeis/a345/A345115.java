package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A345115 Trajectory of 49 under the map x -&gt; A345111(x).
 * @author Gregory Morse
 */
public class A345115 extends Sequence0 {

  private Z mA = Z.valueOf(49);

  @Override
  public Z next() {
    final Z res = mA;
    mA = mA.add(Functions.ROTATE_LEFT.z(mA));
    return res;
  }
}
