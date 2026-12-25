package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a097.A097054;

/**
 * A117896 Number of perfect powers between consecutive squares n^2 and (n+1)^2.
 * @author Gregory Morse
 */
public class A117896 extends Sequence1 {

  private final A097054 mPowers = new A097054();
  private Z mP = mPowers.next();
  private long mN = 0;

  @Override
  public Z next() {
    final Z bound = Z.valueOf(++mN + 1).square();
    long count = 0;
    while (mP.compareTo(bound) < 0) {
      ++count;
      mP = mPowers.next();
    }
    return Z.valueOf(count);
  }
}
