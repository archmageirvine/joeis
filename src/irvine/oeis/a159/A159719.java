package irvine.oeis.a159;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MultisetMaxima;

/**
 * A159719 Number of permutations of 2 indistinguishable copies of 1..n arranged in a circle with exactly 5 local maxima.
 * @author Gregory Morse
 */
public class A159719 extends Sequence1 {

  private final MultisetMaxima mCounter = new MultisetMaxima(2);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.circular(++mN, 5);
  }
}
