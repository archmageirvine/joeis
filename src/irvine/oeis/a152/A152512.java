package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MultisetMaxima;

/**
 * A152512 1/6 of the number of permutations of 5 indistinguishable copies of 1..n with exactly 5 local maxima.
 * @author Gregory Morse
 */
public class A152512 extends Sequence1 {

  private final MultisetMaxima mCounter = new MultisetMaxima(5);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.linear(++mN, 5).divide(6);
  }
}
