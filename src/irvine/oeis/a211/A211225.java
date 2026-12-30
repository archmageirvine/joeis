package irvine.oeis.a211;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A211225 Number of ways to represent sigma(n) as sigma(x) + sigma(y) where x+y = n.
 * @author Gregory Morse
 */
public class A211225 extends Sequence1 {

  private final ArrayList<Z> mValues = new ArrayList<>();

  /** Construct the sequence. */
  public A211225() {
    mValues.add(Z.ZERO);
  }

  /**
   * Function whose additive coincidences are counted.
   * @param n argument
   * @return function value
   */
  protected Z value(final int n) {
    return Functions.SIGMA1.z(n);
  }

  @Override
  public Z next() {
    final int n = mValues.size();
    final Z target = value(n);
    mValues.add(target);
    long count = 0;
    for (int k = 1; k <= n / 2; ++k) {
      if (mValues.get(k).add(mValues.get(n - k)).equals(target)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
