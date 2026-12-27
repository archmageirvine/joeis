package irvine.oeis.a099;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A099649 Solutions to A099648(k) &gt; k; i.e., numbers such that the largest term in the iteration of the A003132() function strictly exceeds the initial value.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A099649 extends FiniteSequence {

  /** Construct the sequence. */
  public A099649() {
    super(1, FINITE, new Z[0]);
    // Four or more digits decrease; at most three digits map to at most 243.
    final int[] seen = new int[244];
    for (int k = 1; k < seen.length; ++k) {
      int n = k;
      while (n <= k && seen[n] != k) {
        seen[n] = k;
        n = Functions.DIGIT_SUM_SQUARES.i(n);
      }
      if (n > k) {
        add(Z.valueOf(k));
      }
    }
  }
}
