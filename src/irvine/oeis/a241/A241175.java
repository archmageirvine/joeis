package irvine.oeis.a241;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A241175 Numbers which cannot be obtained by adding some digit of a number m to m.
 * @author Georg Fischer, Gregory Morse
 */
public class A241175 extends FiniteSequence {

  /** Construct the sequence. */
  public A241175() {
    super(1, FINITE, new Z[0]);
    // For n >= 1000, add either a zero in n or the leading digit of n.
    final boolean[] seen = new boolean[1000];
    for (int n = 1; n < seen.length; ++n) {
      for (int m = n; m > 0; m /= 10) {
        final int k = n + m % 10;
        if (k < seen.length) {
          seen[k] = true;
        }
      }
      if (!seen[n]) {
        add(Z.valueOf(n));
      }
    }
  }
}
