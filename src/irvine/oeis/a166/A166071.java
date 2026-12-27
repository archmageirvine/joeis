package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a137.A137583;

/**
 * A166071 Sum of the atomic numbers in the n-th column of the Janet table of the first 120 elements.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A166071 extends FiniteSequence {

  /** Construct the sequence. */
  public A166071() {
    super(1, FINITE, new Z[0]);
    final A137583 lengths = new A137583();
    final int[] sums = new int[32];
    int z = 0;
    Z t;
    while ((t = lengths.next()) != null) {
      for (int k = sums.length - t.intValue(); k < sums.length; ++k) {
        sums[k] += ++z;
      }
    }
    for (final int sum : sums) {
      add(Z.valueOf(sum));
    }
  }
}
