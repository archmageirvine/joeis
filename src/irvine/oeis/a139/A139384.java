package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A139384 The number of 3-digit multiples of n whose digits sum to n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A139384 extends FiniteSequence {

  /** Construct the sequence. */
  public A139384() {
    super(1, FINITE, new Z[0]);
    final int[] counts = new int[28];
    for (int n = 100; n < 1000; ++n) {
      final int s = Functions.DIGIT_SUM.i(n);
      if (n % s == 0) {
        ++counts[s];
      }
    }
    for (int k = 1; k < counts.length; ++k) {
      add(Z.valueOf(counts[k]));
    }
  }
}
