package irvine.oeis.a272;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A272696 Coxeter number for the reflection group E_n.
 * @author Georg Fischer, Gregory Morse
 */
public class A272696 extends FiniteSequence {

  /** Construct the sequence. */
  public A272696() {
    super(3, FINITE, new Z[0]);
    for (int n = 3; n <= 8; ++n) {
      int h = 1;
      for (int i = 0; i < n; ++i) {
        final int[] v = new int[n];
        v[i] = 1;
        final int[] start = v.clone();
        int order = 0;
        do {
          // Reflect successively in the simple roots of the path
          // of length n-2 and its extra node attached at position 3.
          for (int k = 0; k < n - 1; ++k) {
            v[k] = (k > 0 ? v[k - 1] : 0) + (k < n - 2 ? v[k + 1] : 0) + (k == 2 ? v[n - 1] : 0) - v[k];
          }
          v[n - 1] = (n > 3 ? v[2] : 0) - v[n - 1];
          ++order;
        } while (!Arrays.equals(v, start));
        h = Functions.LCM.i(h, order);
      }
      add(Z.valueOf(h));
    }
  }
}
