package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403679 Number of n-tuples (p_1, p_2, ..., p_n) of Dyck paths of semilength n touching the x-axis at the same points.
 * @author Gregory Morse
 */
public class A403679 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final Z[] counts = new Z[++mN + 1];
    final Z[] choices = new Z[mN + 1];
    counts[0] = Z.ONE;
    // Before the first common return each path is an independent primitive excursion.
    for (int k = 1; k <= mN; ++k) {
      choices[k] = Functions.CATALAN.z(k - 1).pow(mN);
      Z sum = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        sum = sum.add(counts[k - j].multiply(choices[j]));
      }
      counts[k] = sum;
    }
    return counts[mN];
  }
}
