package irvine.oeis.a380;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.SpellingJosephus;

/**
 * A380204 A version of the Josephus problem: a(n) is the surviving integer under the spelling version of the elimination process.
 * @author Gregory Morse
 */
public class A380204 extends Sequence1 {

  private final SpellingJosephus mSteps = new SpellingJosephus(false);
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return Z.valueOf(Josephus.eliminated(mN, mN, mSteps));
  }
}
