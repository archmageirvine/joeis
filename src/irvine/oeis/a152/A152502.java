package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MultisetMaxima;

/**
 * A152502 1/12 of the number of permutations of 3 indistinguishable copies of 1..n with exactly 5 local maxima.
 * @author Gregory Morse
 */
public class A152502 extends Sequence1 {

  private final MultisetMaxima mCounter = new MultisetMaxima(3);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.linear(++mN, 5).divide(12);
  }
}
