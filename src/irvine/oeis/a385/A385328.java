package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.SpellingJosephus;

/**
 * A385328
 * @author Gregory Morse
 */
public class A385328 extends Sequence1 {

  private final SpellingJosephus mSteps = new SpellingJosephus(false);
  private int mN = 0;

  @Override
  public Z next() {
    while (!mSteps.survives(++mN, 0)) {
      // Search in increasing deck size.
    }
    return Z.valueOf(mN);
  }
}
