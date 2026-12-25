package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MultisetMaxima;

/**
 * A152508 1/10 of the number of permutations of 4 indistinguishable copies of 1..n with exactly 6 local maxima.
 * @author Gregory Morse
 */
public class A152508 extends Sequence1 {

  private final MultisetMaxima mCounter = new MultisetMaxima(4);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.linear(++mN, 6).divide(10);
  }
}
