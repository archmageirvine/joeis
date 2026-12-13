package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.SpellingJosephus;

/**
 * A385513 The numbers of people in the "SpellUnder-Down" variant of the Josephus problem such that the last person is freed.
 * @author Gregory Morse
 */
public class A385513 extends Sequence1 {

  private final SpellingJosephus mSteps = new SpellingJosephus(false);
  private int mN = 0;

  @Override
  public Z next() {
    while (!mSteps.survives(++mN, mN - 1)) {
      // Search in increasing deck size.
    }
    return Z.valueOf(mN);
  }
}
