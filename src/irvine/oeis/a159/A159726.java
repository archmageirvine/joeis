package irvine.oeis.a159;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MultisetMaxima;

/**
 * A159726 Number of permutations of 3 indistinguishable copies of 1..n arranged in a circle with exactly 6 local maxima.
 * @author Gregory Morse
 */
public class A159726 extends Sequence1 {

  private final MultisetMaxima mCounter = new MultisetMaxima(3);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.circular(++mN, 6);
  }
}
