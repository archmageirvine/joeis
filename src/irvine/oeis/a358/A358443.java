package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A358443 a(1) = 1. After each newly determined a(n-1), cross out every n-th number in the line of the positive integers. a(n) will be the smallest unused number that has not been crossed out.
 * @author Georg Fischer, Gregory Morse
 */
public class A358443 extends FiniteSequence {

  private boolean crossed(final int k) {
    for (int m = 1; m <= size(); ++m) {
      if ((k - a(m).intValue()) % (m + 1) == 0) {
        return true;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A358443() {
    super(1, FINITE, new Z[0]);
    int start = 1;
    int period = 1;
    while (true) {
      int k = start;
      while (k - start < period && crossed(k)) {
        ++k;
      }
      if (k - start == period) {
        break;
      }
      add(Z.valueOf(k));
      period = Functions.LCM.i(period, size() + 1);
      start = k + 1;
    }
  }
}
