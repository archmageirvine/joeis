package irvine.oeis.a089;

import irvine.math.group.RootOfUnityCharacteristic;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A089036 Number of n X n matrices over GF(3) with characteristic polynomial x^n - 1.
 * @author Gregory Morse
 */
public class A089036 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return RootOfUnityCharacteristic.count(++mN, 3, 3);
  }
}
