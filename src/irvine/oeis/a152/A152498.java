package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MultisetMaxima;

/**
 * A152498 1/3 of the number of permutations of 2 indistinguishable copies of 1..n with exactly 6 local maxima.
 * @author Gregory Morse
 */
public class A152498 extends Sequence1 {

  private final MultisetMaxima mCounter = new MultisetMaxima(2);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.linear(++mN, 6).divide(3);
  }
}
