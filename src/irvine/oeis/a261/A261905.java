package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A261905 Numbers m with the property that there is no number k in the range ceiling(sqrt(3m)) &lt;= k &lt;= floor(sqrt(4m)) with k == m (mod 2).
 * @author Georg Fischer, Gregory Morse
 */
public class A261905 extends FiniteSequence {

  /** Construct the sequence. */
  public A261905() {
    super(1, FINITE, new Z[0]);
    // For m >= 56, (2 - sqrt(3))*sqrt(m) >= 2.
    for (int m = 1; m < 56; ++m) {
      int k = (int) Math.sqrt(4 * m);
      if ((k & 1) != (m & 1)) {
        --k;
      }
      if (k * k < 3 * m) {
        add(Z.valueOf(m));
      }
    }
  }
}
