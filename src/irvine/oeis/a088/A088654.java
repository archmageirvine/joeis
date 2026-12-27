package irvine.oeis.a088;

import irvine.math.group.RootOfUnityCharacteristic;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088654 Number of n X n matrices over GF(4) with characteristic polynomial x^n - 1.
 * @author Gregory Morse
 */
public class A088654 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return RootOfUnityCharacteristic.count(++mN, 4, 2);
  }
}
