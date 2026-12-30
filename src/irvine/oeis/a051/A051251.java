package irvine.oeis.a051;

import irvine.math.polynomial.PalmerSymPowerCycleIndex;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A051251 Number of self-complementary 3-plexes.
 * @author Gregory Morse
 */
public class A051251 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return new PalmerSymPowerCycleIndex().cycleIndex(4, ++mN).eval(2, 0).toZ();
  }
}
