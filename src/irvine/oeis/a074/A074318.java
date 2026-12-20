package irvine.oeis.a074;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A074318 Sum of next n^n terms of the form i^i.
 * @author Georg Fischer
 */
public class A074318 extends LambdaSequence {

  /** Construct the sequence. */
  public A074318() {
    super(1, n -> {
      final long end = Math.addExact(n, Z.valueOf(n).pow(n).longValueExact());
      Z sum = Z.ZERO;
      for (long k = n + 1; k <= end; ++k) {
        sum = sum.add(Z.valueOf(k).pow(k));
      }
      return sum;
    });
  }
}
