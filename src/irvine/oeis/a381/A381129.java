package irvine.oeis.a381;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.SpellingJosephus;

/**
 * A381129
 * @author Gregory Morse
 */
public class A381129 extends Sequence1 {

  private final SpellingJosephus mSteps = new SpellingJosephus(true);
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return Z.valueOf(Josephus.eliminated(mN, mN, mSteps));
  }
}
