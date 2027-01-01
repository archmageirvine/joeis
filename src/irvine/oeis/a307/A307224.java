package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A307224 The total number of combinations for presenting the set of numbers 1 &lt;= k &lt;= sigma(n) as sums of distinct divisors of n.
 * @author Gregory Morse
 */
public class A307224 extends LambdaSequence {

  /** Construct the sequence. */
  public A307224() {
    super(1, n -> {
      Z prod = Z.ONE;
      for (final Z count : A307223.counts(n)) {
        prod = prod.multiply(count);
        if (prod.isZero()) {
          break;
        }
      }
      return prod;
    });
  }
}
