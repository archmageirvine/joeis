package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a025.A025586;

/**
 * A095387 Initial values for 3x+1 trajectories of which the largest term is 9232.
 * @author Gregory Morse
 */
public class A095387 extends Sequence1 {

  private final A025586 mPeak = new A025586();
  private int mN = 0;

  @Override
  public Z next() {
    while (++mN <= 9232) {
      if (mPeak.next().equals(Z.valueOf(9232))) {
        return Z.valueOf(mN);
      }
    }
    return null;
  }
}
