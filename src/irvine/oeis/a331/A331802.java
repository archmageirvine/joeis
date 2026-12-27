package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A331802 Integers having no representation as sum of two nonsquarefree numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A331802 extends FiniteSequence {

  /** Construct the sequence. */
  public A331802() {
    super(1, FINITE, new int[0]);
    // Every n >= 37 is 4a + 9b with a,b positive by the Frobenius bound.
    for (int n = 1; n < 37; ++n) {
      boolean found = false;
      for (int k = 4; 2 * k <= n; ++k) {
        if (Functions.MOBIUS.i(k) == 0 && Functions.MOBIUS.i(n - k) == 0) {
          found = true;
          break;
        }
      }
      if (!found) {
        add(Z.valueOf(n));
      }
    }
  }
}
