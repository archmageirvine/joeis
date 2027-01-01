package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A321751 Sum of coefficients of monomial symmetric functions in the power sum symmetric function of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A321751 extends LambdaSequence {

  private static Z count(final int[] parts, final int k, final int[] sums, final int blocks) {
    if (k == parts.length) {
      Z ways = Z.ONE;
      for (int i = 0; i < blocks; ++i) {
        int multiplicity = 1;
        for (int j = 0; j < i; ++j) {
          if (sums[j] == sums[i]) {
            ++multiplicity;
          }
        }
        ways = ways.multiply(multiplicity);
      }
      return ways;
    }
    Z total = Z.ZERO;
    for (int i = 0; i <= blocks; ++i) {
      sums[i] += parts[k];
      total = total.add(count(parts, k + 1, sums, Math.max(blocks, i + 1)));
      sums[i] -= parts[k];
    }
    return total;
  }

  /** Construct the sequence. */
  public A321751() {
    super(1, n -> count(PrimeIndexChoices.indices(n), 0, new int[Long.SIZE], 0));
  }
}
