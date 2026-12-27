package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A336025 Numbers m providing record values for the proportion of nonsquarefree integers in the interval [1, m].
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A336025 extends FiniteSequence {

  /** Construct the sequence. */
  public A336025() {
    super(1, FINITE, new int[0]);
    // Rogers proved that the squarefree proportion is at least 53/88.
    int count = 0;
    int num = 0;
    int den = 1;
    for (int n = 1; 88 * num < 35 * den; ++n) {
      if (Functions.MOBIUS.i(n) == 0 && ++count * den > n * num) {
        num = count;
        den = n;
        add(Z.valueOf(n));
      }
    }
  }
}
