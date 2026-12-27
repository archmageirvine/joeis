package irvine.oeis.a078;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A078135 Numbers which cannot be written as a sum of squares &gt; 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A078135 extends FiniteSequence {

  /** Construct the sequence. */
  public A078135() {
    super(1, FINITE, new Z[0]);
    // Every integer above 4*9-4-9 is already a sum of 4's and 9's.
    final BitSet sums = new BitSet();
    sums.set(0);
    for (int n = 1; n <= 23; ++n) {
      for (int k = 2; k * k <= n; ++k) {
        if (sums.get(n - k * k)) {
          sums.set(n);
          break;
        }
      }
      if (!sums.get(n)) {
        add(Z.valueOf(n));
      }
    }
  }
}
