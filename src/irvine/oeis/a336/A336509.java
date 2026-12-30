package irvine.oeis.a336;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A336509 Even squarefree numbers k such that d_{i+1}/d_i &lt; 2 for all 1 &lt; i &lt; tau(k) - 1, where 1 = d_1 &lt; d_2 &lt; ... &lt; d_tau(k) = k are the divisors of k, and tau(k) is their number (A000005).
 * @author Gregory Morse
 */
public class A336509 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A336509() {
    super(1, 6, 6, k -> {
      // The first interior ratio forces 3 | k, and if k > 6 the next forces 5 | k.
      if ((k > 6 && k % 5 != 0) || k % 4 == 0 || k % 9 == 0 || k % 25 == 0) {
        return false;
      }
      final FactorSequence fs = Jaguar.factor(k);
      if (!fs.isSquareFree()) {
        return false;
      }
      final Z[] d = fs.divisorsSorted();
      for (int i = 2; i < d.length - 1; ++i) {
        if (d[i].compareTo(d[i - 1].multiply2()) >= 0) {
          return false;
        }
      }
      return true;
    });
  }
}
