package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A329914 Numbers k such that there exist numbers M_k which, when 1 is placed at both ends of M_k, the number M_k is multiplied by k.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A329914 extends FiniteSequence {

  /** Construct the sequence. */
  public A329914() {
    super(1, FINITE, new int[0]);
    // Use q >= 2 as in the OEIS comments (q = 1 would also give 111).
    // For q digits, (k-10)M = 10^(q+1)+1; the size of M forces 10 < k-10 <= 100.
    for (int d = 11; d <= 100; ++d) {
      if (Functions.GCD.i(d, 10) == 1) {
        int r = 1;
        do {
          r = 10 * r % d;
        } while (r != 1 && r != d - 1);
        if (r == d - 1) {
          add(Z.valueOf(d + 10));
        }
      }
    }
  }
}
